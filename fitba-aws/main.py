try:
    import os
    import requests
    import signal
    import sys
    import tomli
    import time
    import logging
    import pytz
    from datetime import datetime
    from pathlib import Path
except ModuleNotFoundError as e:
    print(f"Missing module: {e.name}")
    sys.exit(1)

AWS_REQUEST_TIMEOUT = 5

def main():

    config_data = load_configuration()

    configure_logging(config_data['logging']['log_file'], config_data['logging']['level'])

    logging.info('AWS Monitor Start')

    configure_stop_signals()

    argentina_tz = pytz.timezone('America/Argentina/Buenos_Aires')

    fitba_api = config_data['fitba']['api_url']
    station_id = config_data['fitba']['station_id']

    aws_host = config_data['aws']['host']
    aws_query_frequency_seconds = (config_data['aws']['query_frequency_seconds'])

    while True:
        try:
            logging.info(f"Requesting data to {aws_host}")

            aws_response = requests.get(aws_host, timeout=AWS_REQUEST_TIMEOUT)

            aws_response.raise_for_status()

            if (aws_response.status_code == 200):
                logging.info('Request to AWS success')

                try:
                    aws_data = aws_response.content
                    aws_data = aws_data.decode('utf-8') if isinstance(aws_data, bytes) else aws_data

                    current_time_argentina = datetime.now(argentina_tz).strftime("%Y-%m-%dT%H:%M:%S")

                    payload = {"stationId": station_id, "awsData": aws_data, "createdAt": current_time_argentina}

                    response = requests.post(fitba_api, json=payload)
                    response.raise_for_status()
                    
                    logging.info(f"{response.text} {current_time_argentina}")
                except requests.exceptions.RequestException as e:
                    logging.error(f"Error send message {e}")
            else:
                logging.error('Request to AWS failed')
        except requests.Timeout:
            logging.error(f"Request to {aws_host} timed out after "f"{AWS_REQUEST_TIMEOUT} seconds")
        except requests.exceptions.RequestException as e:
            logging.error(f"Request to {aws_host} failed with error {e}")

        time.sleep(aws_query_frequency_seconds)

        if config_data['logging']['testing'] == "True":
            sys.exit(0)

def configure_stop_signals():
    signal.signal(signal.SIGTERM, stop_service)
    signal.signal(signal.SIGINT, stop_service)

def stop_service(signal_number, frame):
    logging.info('Service stop requested, normal stop')
    sys.exit(0)

def load_configuration():
    try:
        config_default_locations = [
            '/etc/awsmonitor/config.toml',
            './config.toml'
        ]

        config_file = None
        for location in config_default_locations:
            if os.path.isfile(location):
                config_file = location
                print(f"Loaded {config_file}")
                break

        if config_file is None:
            raise FileNotFoundError('Configuration file not found')

        with open(config_file, 'rb') as f:
            config_data = tomli.load(f)

        return config_data
    except tomli.TOMLDecodeError as e:
        print(f"Error decoding TOML file: {e}")
        sys.exit(1)

def configure_logging(log_filename, log_level):
    directory = Path(log_filename).parent
    directory.mkdir(parents=True, exist_ok=True)

    logging_levels = {
            'debug': logging.DEBUG,
            'info': logging.INFO,
            'warning': logging.WARNING,
            'error': logging.ERROR,
            'critical': logging.CRITICAL
            }

    logging.basicConfig(filename=log_filename, level=logging_levels[log_level],
                        format='%(asctime)s - %(levelname)s - %(message)s',
                        filemode='a')

if __name__ == "__main__":
    main()
