SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';
SET time_zone = '-3:00';

CREATE SCHEMA IF NOT EXISTS `fitbadb` DEFAULT CHARACTER SET utf8mb4; 
SET NAMES utf8mb4;
USE `fitbadb`;

CREATE TABLE IF NOT EXISTS `fitbadb`.`roles` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` DATE NOT NULL,
  `enable` BIT(1) NOT NULL DEFAULT 1,
  `rol_name` VARCHAR(45) NOT NULL,
  `updated_at` DATE NOT NULL,
  PRIMARY KEY (`id`)
);

CREATE TABLE IF NOT EXISTS `fitbadb`.`users` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `email` VARCHAR(45),
  `username` VARCHAR(45) NOT NULL,
  `enable` BIT(1) NOT NULL DEFAULT 1,
  `created_at` DATE NOT NULL,
  `updated_at` DATE NOT NULL,
  `id_role` INT NOT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_users_roles` FOREIGN KEY (`id_role`)
      REFERENCES `fitbadb`.`roles` (`id`)
      ON DELETE NO ACTION ON UPDATE NO ACTION
);

CREATE TABLE IF NOT EXISTS `fitbadb`.`stations` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `address` VARCHAR(255),
  `altitude` DOUBLE,
  `created_at` DATETIME,
  `enabled` BIT(1),
  `latitude` DOUBLE,
  `longitude` DOUBLE,
  `name` VARCHAR(255),
  `reference` VARCHAR(255),
  `updated_at` DATETIME,
  `last_data_update` DATETIME DEFAULT NULL,
  PRIMARY KEY (`id`)
);

INSERT INTO `fitbadb`.`stations` (`id`, `address`, `altitude`, `created_at`, `enabled`, `latitude`, `longitude`, `name`, `reference`, `updated_at`, `last_data_update`) VALUES 
  (1, 'diec', 0, NOW(), b'1', -38.6949, -62.24701, 'diec', 'Universidad Nacional del Sur', NOW(), NULL),
  (2, 'naposta', 0, NOW(), b'1', -38.32807, -62.33355, 'naposta', 'Naposta', NOW(), NULL),
  (3, 'barrow', 0, NOW(), b'1', -38.32, -60.24166, 'barrow', 'Barrow', NOW(), NULL),
  (4, 'chascomus', 0, NOW(), b'1', -35.74359, 58.05707, 'chascomus', 'Chascomús', NOW(), NULL),
  (5, 'corfo', 0, NOW(), b'1', -39.39472, -62.63277, 'corfo', 'Corfo', NOW(), NULL),
  (6, 'patagones', 0, NOW(), b'1', -40.66388, -62.88527, 'patagones', 'Patagones', NOW(), NULL),
  (7, 'elpato', 0, NOW(), b'1', 0, 0, 'elpato', 'El Pato', NOW(), NULL),
  (8, 'albardon', 0, NOW(), b'1', -36.7406, -58.91546, 'albardon', 'Rausch', NOW(), NULL),
  (9, 'bellocq', 0, NOW(), b'1', -35.93143, -61.49007, 'bellocq', 'Bellocq', NOW(), NULL),
  (10, 'miramar', 0, NOW(), b'1', -38.15634, -57.99252, 'miramar', 'Miramar', NOW(), NULL);

CREATE TABLE IF NOT EXISTS `fitbadb`.`stations_data` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `bar` DOUBLE,
  `created_at` DATETIME,
  `date` DATE,
  `dew_point` DOUBLE,
  `enabled` BIT(1),
  `humidity` DOUBLE,
  `maximum_direction` VARCHAR(255),
  `maximum_speed` DOUBLE,
  `rain` DOUBLE,
  `rain_intensity` DOUBLE,
  `temperature` DOUBLE,
  `thermal_sensation` DOUBLE,
  `time` TIME,
  `updated_at` DATETIME,
  `wind_direction` VARCHAR(255),
  `wind_speed` DOUBLE,
  `id_station` INT NOT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_stations_data_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
); 

INSERT INTO `fitbadb`.`stations_data` (`bar`, `created_at`, `date`, `dew_point`, `enabled`, `humidity`, `maximum_direction`, `maximum_speed`, `rain`, `rain_intensity`, `temperature`, `thermal_sensation`, `time`, `updated_at`, `wind_direction`, `wind_speed`, `id_station`) VALUES
  (1015, NOW(), CURDATE(), 10, b'1', 40, 'N', 20, 0, 0, 22, 22, '12:00:00', NOW(), 'N', 10, 1),
  (1016, NOW(), CURDATE(), 11, b'1', 42, 'NE', 18, 0, 0, 22, 22, '12:00:00', NOW(), 'NE', 12, 2),
  (1014, NOW(), CURDATE(), 9, b'1', 38, 'E', 15, 0, 0, 22, 22, '12:00:00', NOW(), 'E', 8, 3),
  (1013, NOW(), CURDATE(), 10, b'1', 41, 'SE', 17, 0, 0, 22, 22, '12:00:00', NOW(), 'SE', 9, 4),
  (1015, NOW(), CURDATE(), 10, b'1', 39, 'S', 16, 0, 0, 22, 22, '12:00:00', NOW(), 'S', 11, 5),
  (1016, NOW(), CURDATE(), 12, b'1', 43, 'SO', 19, 0, 0, 22, 22, '12:00:00', NOW(), 'SO', 13, 6),
  (1014, NOW(), CURDATE(), 9, b'1', 37, 'O', 14, 0, 0, 22, 22, '12:00:00', NOW(), 'O', 7, 7),
  (1015, NOW(), CURDATE(), 10, b'1', 40, 'NO', 20, 0, 0, 22, 22, '12:00:00', NOW(), 'NO', 10, 8),
  (1013, NOW(), CURDATE(), 8, b'1', 36, 'N', 13, 0, 0, 22, 22, '12:00:00', NOW(), 'N', 6, 9),
  (1014, NOW(), CURDATE(), 9, b'1', 38, 'NE', 15, 0, 0, 22, 22, '12:00:00', NOW(), 'NE', 8, 10);

CREATE TABLE IF NOT EXISTS `fitbadb`.`variables` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME,
  `enabled` BIT(1),
  `name` VARCHAR(45),
  `rank_since` DOUBLE,
  `rank_until` DOUBLE,
  `space` DOUBLE,
  `unit` VARCHAR(45),
  `updated_at` DATETIME,
  `var_default` DOUBLE,
  PRIMARY KEY (`id`)
); 

INSERT INTO `fitbadb`.`variables` (`id`, `created_at`, `enabled`, `name`, `rank_since`, `rank_until`, `space`, `unit`, `updated_at`, `var_default`) VALUES 
  (1, '2022-11-03', b'1', 'rain', '0', '300', '5', 'mm', '2022-11-03', '0'),
  (2, '2022-11-03', b'1', 'wind_speed', '0', '100', '5', 'km/h', '2022-11-03', '0'),
  (3, '2022-11-03', b'1', 'Temperature', '-15', '40', '1', '°C', '2022-11-03', '0'),
  (4, '2022-11-03', b'1', 'Humidity', '0', '100', '1', '%', '2022-11-03', '0'),
  (5, '2022-11-03', b'1', 'Dew Point', '-30', '40', '1', '°C', '2022-11-03', '0'),
  (6, '2022-11-03', b'1', 'Wind Direction', '0', '360', '1', '', '2022-11-03', '0'),
  (7, '2022-11-03', b'1', 'Perceived Temperature', '-30', '50', '1', '°C', '2022-11-03', '0'),
  (8, '2022-11-03', b'1', 'Pressure', '800', '1100', '1', 'Hpa', '2022-11-03', '0');

CREATE TABLE IF NOT EXISTS `stations_raw_data` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `bar` DOUBLE DEFAULT NULL,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `date` DATE DEFAULT NULL,
  `dew_point` DOUBLE DEFAULT NULL,
  `enabled` BIT(1) DEFAULT NULL,
  `humidity` DOUBLE DEFAULT NULL,
  `maximum_direction` VARCHAR(255) DEFAULT NULL,
  `maximum_speed` DOUBLE DEFAULT NULL,
  `rain` DOUBLE DEFAULT NULL,
  `rain_intensity` DOUBLE DEFAULT NULL,
  `temperature` DOUBLE DEFAULT NULL,
  `thermal_sensation` DOUBLE DEFAULT NULL,
  `time` TIME DEFAULT NULL,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `wind_direction` VARCHAR(255) DEFAULT NULL,
  `wind_speed` DOUBLE DEFAULT NULL,
  `thw_index` DOUBLE DEFAULT NULL,
  `24hs_rain` DOUBLE DEFAULT NULL,
  `storm_rain` DOUBLE DEFAULT NULL,
  `month_rain` DOUBLE DEFAULT NULL,
  `year_rain` DOUBLE DEFAULT NULL,
  `1hour_rain` DOUBLE DEFAULT NULL,
  `daily_rain` DOUBLE DEFAULT NULL,
  `id_station` INT(11) NOT NULL,
  `processed_at` DATETIME DEFAULT NULL,
  `error_description` VARCHAR(255) DEFAULT NULL,
  `processed` TINYINT(1) DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY  (`id_station`)
);

CREATE TABLE IF NOT EXISTS `fitbadb`.`frequencies` (
   `id` INT NOT NULL AUTO_INCREMENT,
   `name` VARCHAR(45),
   `frequency`  INT(11) NOT NULL,
   `updated_at` DATETIME,
   `created_at` DATETIME,
   PRIMARY KEY (`id`)
); 

INSERT INTO `fitbadb`.`frequencies` (`id`, `name`, `frequency`, `updated_at`, `created_at`) VALUES 
  (1, 'ALTA', 1, '2023-05-10', '2023-05-10'),
  (2, 'MEDIA', 6, '2023-05-10', '2023-05-10'),
  (3, 'BAJA', 24, '2023-05-10', '2023-05-10');

CREATE TABLE IF NOT EXISTS   `fitbadb`.`history_humidity` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `id_station` INT(11) NOT NULL,
  `year` INT DEFAULT NULL,
  `january_humidity` DOUBLE DEFAULT NULL,
  `february_humidity` DOUBLE DEFAULT NULL,
  `march_humidity` DOUBLE DEFAULT NULL,
  `april_humidity` DOUBLE DEFAULT NULL,
  `may_humidity` DOUBLE DEFAULT NULL,
  `june_humidity` DOUBLE DEFAULT NULL,
  `july_humidity` DOUBLE DEFAULT NULL,
  `august_humidity` DOUBLE DEFAULT NULL,
  `september_humidity` DOUBLE DEFAULT NULL,
  `october_humidity` DOUBLE DEFAULT NULL,
  `november_humidity` DOUBLE DEFAULT NULL,
  `december_humidity` DOUBLE DEFAULT NULL,
  `annual_humidity` DOUBLE DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_history_humidity_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
);

CREATE TABLE IF NOT EXISTS  `fitbadb`.`history_precipitation` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `id_station` INT(11) NOT NULL,
  `year` DOUBLE DEFAULT NULL,
  `january_precipitation` DOUBLE DEFAULT NULL,
  `february_precipitation` DOUBLE DEFAULT NULL,
  `march_precipitation` DOUBLE DEFAULT NULL,
  `april_precipitation` DOUBLE DEFAULT NULL,
  `may_precipitation` DOUBLE DEFAULT NULL,
  `june_precipitation` DOUBLE DEFAULT NULL,
  `july_precipitation` DOUBLE DEFAULT NULL,
  `august_precipitation` DOUBLE DEFAULT NULL,
  `september_precipitation` DOUBLE DEFAULT NULL,
  `october_precipitation` DOUBLE DEFAULT NULL,
  `november_precipitation` DOUBLE DEFAULT NULL,
  `december_precipitation` DOUBLE DEFAULT NULL,
  `annual_precipitation` DOUBLE DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_history_precipitation_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
);

CREATE TABLE IF NOT EXISTS  `fitbadb`.`history_pressure` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `id_station` INT(11) NOT NULL,
  `year` DOUBLE DEFAULT NULL,
  `january_pressure` DOUBLE DEFAULT NULL,
  `february_pressure` DOUBLE DEFAULT NULL,
  `march_pressure` DOUBLE DEFAULT NULL,
  `april_pressure` DOUBLE DEFAULT NULL,
  `may_pressure` DOUBLE DEFAULT NULL,
  `june_pressure` DOUBLE DEFAULT NULL,
  `july_pressure` DOUBLE DEFAULT NULL,
  `august_pressure` DOUBLE DEFAULT NULL,
  `september_pressure` DOUBLE DEFAULT NULL,
  `october_pressure` DOUBLE DEFAULT NULL,
  `november_pressure` DOUBLE DEFAULT NULL,
  `december_pressure` DOUBLE DEFAULT NULL,
  `annual_pressure` DOUBLE DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_history_pressure_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
);

CREATE TABLE IF NOT EXISTS   `fitbadb`.`history_temperature` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `id_station` INT(11) NOT NULL,
  `year` DOUBLE DEFAULT NULL,
  `january_temperature_med` DOUBLE DEFAULT NULL,
  `january_temperature_max` DOUBLE DEFAULT NULL,
  `january_temperature_min` DOUBLE DEFAULT NULL,
  `february_temperature_med` DOUBLE DEFAULT NULL,
  `february_temperature_max` DOUBLE DEFAULT NULL,
  `february_temperature_min` DOUBLE DEFAULT NULL,
  `march_temperature_med` DOUBLE DEFAULT NULL,
  `march_temperature_max` DOUBLE DEFAULT NULL,
  `march_temperature_min` DOUBLE DEFAULT NULL,
  `april_temperature_med` DOUBLE DEFAULT NULL,
  `april_temperature_max` DOUBLE DEFAULT NULL,
  `april_temperature_min` DOUBLE DEFAULT NULL,
  `may_temperature_med` DOUBLE DEFAULT NULL,
  `may_temperature_max` DOUBLE DEFAULT NULL,
  `may_temperature_min` DOUBLE DEFAULT NULL,
  `june_temperature_med` DOUBLE DEFAULT NULL,
  `june_temperature_max` DOUBLE DEFAULT NULL,
  `june_temperature_min` DOUBLE DEFAULT NULL,
  `july_temperature_med` DOUBLE DEFAULT NULL,
  `july_temperature_max` DOUBLE DEFAULT NULL,
  `july_temperature_min` DOUBLE DEFAULT NULL,
  `august_temperature_med` DOUBLE DEFAULT NULL,
  `august_temperature_max` DOUBLE DEFAULT NULL,
  `august_temperature_min` DOUBLE DEFAULT NULL,
  `september_temperature_med` DOUBLE DEFAULT NULL,
  `september_temperature_max` DOUBLE DEFAULT NULL,
  `september_temperature_min` DOUBLE DEFAULT NULL,
  `october_temperature_med` DOUBLE DEFAULT NULL,
  `october_temperature_max` DOUBLE DEFAULT NULL,
  `october_temperature_min` DOUBLE DEFAULT NULL,
  `november_temperature_med` DOUBLE DEFAULT NULL,
  `november_temperature_max` DOUBLE DEFAULT NULL,
  `november_temperature_min` DOUBLE DEFAULT NULL,
  `december_temperature_med` DOUBLE DEFAULT NULL,
  `december_temperature_max` DOUBLE DEFAULT NULL,
  `december_temperature_min` DOUBLE DEFAULT NULL,
  `annual_temperature_med` DOUBLE DEFAULT NULL,
  `annual_temperature_max` DOUBLE DEFAULT NULL,
  `annual_temperature_min` DOUBLE DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_history_temperature_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
);

CREATE TABLE IF NOT EXISTS   `fitbadb`.`history_wind` (
   `id` INT(11) NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `id_station` INT(11) NOT NULL,
  `year` DOUBLE DEFAULT NULL,
  `january_wind_speed` DOUBLE DEFAULT NULL,
  `january_wind_direction` varchar(255) DEFAULT NULL,
  `february_wind_speed` DOUBLE DEFAULT NULL,
  `february_wind_direction` varchar(255) DEFAULT NULL,
  `march_wind_speed` DOUBLE DEFAULT NULL,
  `march_wind_direction` varchar(255) DEFAULT NULL,
  `april_wind_speed` DOUBLE DEFAULT NULL,
  `april_wind_direction` varchar(255) DEFAULT NULL,
  `may_wind_speed` DOUBLE DEFAULT NULL,
  `may_wind_direction` varchar(255) DEFAULT NULL,
  `june_wind_speed` DOUBLE DEFAULT NULL,
  `june_wind_direction` varchar(255) DEFAULT NULL,
  `july_wind_speed` DOUBLE DEFAULT NULL,
  `july_wind_direction` varchar(255) DEFAULT NULL,
  `august_wind_speed` DOUBLE DEFAULT NULL,
  `august_wind_direction` varchar(255) DEFAULT NULL,
  `september_wind_speed` DOUBLE DEFAULT NULL,
  `september_wind_direction` varchar(255) DEFAULT NULL,
  `october_wind_speed` DOUBLE DEFAULT NULL,
  `october_wind_direction` varchar(255) DEFAULT NULL,
  `november_wind_speed` DOUBLE DEFAULT NULL,
  `november_wind_direction` varchar(255) DEFAULT NULL,
  `december_wind_speed` DOUBLE DEFAULT NULL,
  `december_wind_direction` varchar(255) DEFAULT NULL,
  `annual_wind_speed` DOUBLE DEFAULT NULL,
  `annual_wind_direction` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_history_wind_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
);

CREATE TABLE IF NOT EXISTS  `fitbadb`.`history_maximum_wind` (
   `id` INT(11) NOT NULL AUTO_INCREMENT,
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `id_station` INT(11) NOT NULL,
  `year` DOUBLE DEFAULT NULL,
  `january_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `january_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `february_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `february_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `march_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `march_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `april_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `april_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `may_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `may_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `june_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `june_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `july_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `july_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `august_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `august_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `september_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `september_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `october_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `october_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `november_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `november_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `december_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `december_maximum_wind_direction` varchar(255) DEFAULT NULL,
  `annual_maximum_wind_speed` DOUBLE DEFAULT NULL,
  `annual_maximum_wind_direction` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `fk_history_maximum_wind_stations`
    FOREIGN KEY (`id_station`)
    REFERENCES `fitbadb`.`stations` (`id`)
) ;

CREATE TABLE IF NOT EXISTS `fitbadb`.`winds_alert` (
  `amount` int NOT NULL,
  `lst_direction` varchar(250) NOT NULL,
  `max_intensity` double NOT NULL,
  `min_intensity` double NOT NULL,
  `id` int NOT NULL,
  PRIMARY KEY (`id`)
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `fitbadb`.`alerts_users` (
  `id_alert` int NOT NULL,
  `id_user` int NOT NULL,
  PRIMARY KEY (`id_alert`,`id_user`),
  KEY `FKpha5145krh2q0h5x48ap6c6jx` (`id_user`)
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `fitbadb`.`alerts_log` (
  id int NOT NULL AUTO_INCREMENT,
  resolved bit(1) NOT NULL,
  resolved_at datetime DEFAULT NULL,
  sent bit(1) DEFAULT NULL,
  sent_at datetime DEFAULT NULL,
  triggered_on datetime NOT NULL,
  id_alert int NOT NULL,
  PRIMARY KEY (id),
  KEY (id_alert)
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `fitbadb`.`alerts` (
  id int NOT NULL AUTO_INCREMENT,
  created_at datetime NOT NULL,
  enabled bit(1) NOT NULL,
  lst_days varchar(250) NOT NULL,
  lst_stripe varchar(250) NOT NULL,
  updated_at datetime NOT NULL,
  id_frequency int DEFAULT NULL,
  id_station int DEFAULT NULL,
  id_user int DEFAULT NULL,
  PRIMARY KEY (id),
  KEY  (id_frequency),
  KEY  (id_station),
  KEY  (id_user)
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `fitbadb`.`rains_alert` (
  interval_minutes int NOT NULL,
  millimeters double NOT NULL,
  id int NOT NULL,
  PRIMARY KEY (id)
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `fitbadb`.`message` (
  id int NOT NULL AUTO_INCREMENT,
  created_at TIMESTAMP,
  aws_data LONGTEXT,
  station_id VARCHAR(255),
  PRIMARY KEY (id)
  ) DEFAULT CHARSET=utf8mb4;

-- CREACION SP'S

DELIMITER $$
CREATE PROCEDURE `process_data_one_station`(IN minutes_lapse INT, IN station_id_to_process INT)
BEGIN
    DECLARE finished INT DEFAULT 0;
    DECLARE id_raw_data_var INT;
    DECLARE id_station_var INT;
    DECLARE bar_var DOUBLE;
    DECLARE date_var DATE;
    DECLARE time_var TIME;
    DECLARE dew_point_var DOUBLE;
    DECLARE humidity_var DOUBLE;
    DECLARE maximum_direction_var VARCHAR(255);
    DECLARE maximum_speed_var DOUBLE;
    DECLARE rain_var DOUBLE;
    DECLARE rain_intensity_var DOUBLE;
    DECLARE temperature_var DOUBLE;
    DECLARE thermal_sensation_var DOUBLE;
    DECLARE wind_speed_var DOUBLE;
    DECLARE wind_direction_var VARCHAR(255);
    DECLARE init BOOLEAN;
    DECLARE date_to_insert DATE;
    DECLARE time_to_reference TIME;
    DECLARE last_time_to_insert DATETIME;
    DECLARE id_station_to_insert INT;
    DECLARE date_now DATETIME;

    DECLARE cur_stations_raw_data CURSOR FOR 
        SELECT id, id_station, bar, date, time, dew_point, humidity, maximum_direction, 
               maximum_speed, rain, rain_intensity, temperature, thermal_sensation, 
               wind_speed, wind_direction
        FROM stations_raw_data
        WHERE id_station = station_id_to_process
          AND processed = '0'
          AND error_description IS NULL
        ORDER BY date ASC, time ASC;

    DECLARE CONTINUE HANDLER FOR NOT FOUND SET finished = 1;

    DROP TABLE IF EXISTS `stations_raw_data_temporary`;

    CREATE TABLE `stations_raw_data_temporary` (
        `id_temporary` INT,
        `bar_temporary` DOUBLE DEFAULT NULL,
        `date_temporary` DATE DEFAULT NULL,
        `dew_point_temporary` DOUBLE DEFAULT NULL,
        `humidity_temporary` DOUBLE DEFAULT NULL,
        `maximum_direction_temporary` VARCHAR(255) DEFAULT NULL,
        `maximum_speed_temporary` DOUBLE DEFAULT NULL,
        `rain_temporary` DOUBLE DEFAULT NULL,
        `rain_intensity_temporary` DOUBLE DEFAULT NULL,
        `temperature_temporary` DOUBLE DEFAULT NULL,
        `thermal_sensation_temporary` DOUBLE DEFAULT NULL,
        `time_temporary` TIME DEFAULT NULL,
        `wind_direction_temporary` VARCHAR(255) DEFAULT NULL,
        `wind_speed_temporary` DOUBLE DEFAULT NULL,
        `id_station_temporary` INT NOT NULL,
        PRIMARY KEY (`id_temporary`),
        KEY (`id_station_temporary`)
    );

    OPEN cur_stations_raw_data;
    SET init = FALSE;

    insert_station_data: LOOP
        FETCH cur_stations_raw_data INTO 
            id_raw_data_var, id_station_var, bar_var, date_var, time_var,
            dew_point_var, humidity_var, maximum_direction_var, maximum_speed_var,
            rain_var, rain_intensity_var, temperature_var, thermal_sensation_var,
            wind_speed_var, wind_direction_var;

        IF finished = 1 THEN
            INSERT INTO stations_data (
                `bar`, `created_at`, `date`, `dew_point`, `enabled`, `humidity`,
                `maximum_direction`, `maximum_speed`, `rain`, `rain_intensity`,
                `temperature`, `thermal_sensation`, `time`, `updated_at`, 
                `wind_direction`, `wind_speed`, `id_station`
            )
            SELECT 
                ROUND(AVG(bar_temporary), 2),
                NOW(),
                (SELECT date_temporary 
                 FROM stations_raw_data_temporary 
                 ORDER BY date_temporary, time_temporary DESC LIMIT 1),
                ROUND(AVG(dew_point_temporary), 2),
                TRUE,
                ROUND(AVG(humidity_temporary), 2),
                (SELECT maximum_direction_temporary 
                 FROM stations_raw_data_temporary 
                 WHERE maximum_direction_temporary IS NOT NULL AND maximum_direction_temporary != ''
                 ORDER BY maximum_speed_temporary DESC, date_temporary DESC, time_temporary DESC LIMIT 1),
                MAX(maximum_speed_temporary),
                ROUND(SUM(rain_temporary), 2),
                ROUND(AVG(rain_intensity_temporary), 2),
                ROUND(AVG(temperature_temporary), 2),
                ROUND(AVG(thermal_sensation_temporary), 2),
                (SELECT time_temporary 
                 FROM stations_raw_data_temporary 
                 ORDER BY date_temporary, time_temporary DESC LIMIT 1),
                NOW(),
                (SELECT wind_direction_temporary 
                 FROM stations_raw_data_temporary 
                 WHERE wind_direction_temporary IS NOT NULL AND wind_direction_temporary != ''
                 ORDER BY date_temporary DESC, time_temporary DESC LIMIT 1),
                ROUND(AVG(wind_speed_temporary), 2),
                id_station_temporary
            FROM stations_raw_data_temporary
            WHERE id_station_temporary = station_id_to_process
            GROUP BY id_station_temporary, date_temporary, time_temporary
            ORDER BY date_temporary, time_temporary;

            DELETE FROM stations_raw_data_temporary 
            WHERE id_station_temporary = station_id_to_process;

            LEAVE insert_station_data;
        END IF;

        IF init = FALSE THEN
            SET date_to_insert = date_var;
            SET time_to_reference = ADDTIME(time_var, CONCAT('00:', minutes_lapse, ':00'));
            IF time_to_reference >= '24:00:00' THEN 
                SET time_to_reference = '23:59:59';
            END IF;
            SET last_time_to_insert = CONCAT(date_var, ' ', time_to_reference);
            SET init = TRUE;
        END IF;

        IF NOT (date_to_insert = date_var AND time_var <= time_to_reference) THEN
            INSERT INTO stations_data (
                `bar`, `created_at`, `date`, `dew_point`, `enabled`, `humidity`,
                `maximum_direction`, `maximum_speed`, `rain`, `rain_intensity`,
                `temperature`, `thermal_sensation`, `time`, `updated_at`, 
                `wind_direction`, `wind_speed`, `id_station`
            )
            SELECT 
                ROUND(AVG(bar_temporary), 2),
                NOW(),
                (SELECT date_temporary 
                 FROM stations_raw_data_temporary 
                 ORDER BY date_temporary, time_temporary DESC LIMIT 1),
                ROUND(AVG(dew_point_temporary), 2),
                TRUE,
                ROUND(AVG(humidity_temporary), 2),
                (SELECT maximum_direction_temporary 
                 FROM stations_raw_data_temporary 
                 WHERE maximum_direction_temporary IS NOT NULL AND maximum_direction_temporary != ''
                 ORDER BY maximum_speed_temporary DESC, date_temporary DESC, time_temporary DESC LIMIT 1),
                MAX(maximum_speed_temporary),
                ROUND(SUM(rain_temporary), 2),
                ROUND(AVG(rain_intensity_temporary), 2),
                ROUND(AVG(temperature_temporary), 2),
                ROUND(AVG(thermal_sensation_temporary), 2),
                (SELECT time_temporary 
                 FROM stations_raw_data_temporary 
                 ORDER BY date_temporary, time_temporary DESC LIMIT 1),
                NOW(),
                (SELECT wind_direction_temporary 
                 FROM stations_raw_data_temporary 
                 WHERE wind_direction_temporary IS NOT NULL AND wind_direction_temporary != ''
                 ORDER BY date_temporary DESC, time_temporary DESC LIMIT 1),
                ROUND(AVG(wind_speed_temporary), 2),
                id_station_temporary
            FROM stations_raw_data_temporary
            WHERE id_station_temporary = station_id_to_process
            GROUP BY id_station_temporary, date_temporary, time_temporary
            ORDER BY date_temporary, time_temporary;

            DELETE FROM stations_raw_data_temporary 
            WHERE id_station_temporary = station_id_to_process;

            SET date_to_insert = date_var;
            SET time_to_reference = ADDTIME(time_var, CONCAT('00:', minutes_lapse, ':00'));
            IF time_to_reference >= '24:00:00' THEN 
                SET time_to_reference = '23:59:59';
            END IF;
            SET last_time_to_insert = CONCAT(date_var, ' ', time_to_reference);
        END IF;

        SET date_now = NOW();
        IF last_time_to_insert > date_now THEN
            SET finished = 1;
        END IF;

        IF last_time_to_insert < date_now THEN
            INSERT INTO stations_raw_data_temporary (
                `id_temporary`, `id_station_temporary`, `bar_temporary`, `date_temporary`,
                `time_temporary`, `dew_point_temporary`, `humidity_temporary`, 
                `maximum_direction_temporary`, `maximum_speed_temporary`, `rain_temporary`,
                `rain_intensity_temporary`, `temperature_temporary`, `thermal_sensation_temporary`,
                `wind_speed_temporary`, `wind_direction_temporary`
            )
            VALUES (
                id_raw_data_var, id_station_var, bar_var, date_var, time_var,
                dew_point_var, humidity_var, maximum_direction_var, maximum_speed_var,
                rain_var, rain_intensity_var, temperature_var, thermal_sensation_var,
                wind_speed_var, wind_direction_var
            );

            UPDATE stations_raw_data 
            SET processed_at = NOW(), processed = '1'
            WHERE id = id_raw_data_var;
        END IF;
    END LOOP insert_station_data;

    CLOSE cur_stations_raw_data;

    DROP TABLE IF EXISTS `stations_raw_data_temporary`;
END $$
DELIMITER ;

-- SP 3
DELIMITER $$
CREATE PROCEDURE `insertarData`(IN id_estacion INT,IN fecha DATE,IN hora TIME,IN viento_direccion VARCHAR(5),IN viento_velocidad DOUBLE,IN humedad DOUBLE, IN direccion_maxima VARCHAR(5),IN velocidad_maxima DOUBLE, IN lluvia DOUBLE,IN lluvia_intensidad DOUBLE, IN temperatura DOUBLE,IN sensacion_termica DOUBLE,IN punto_rocio DOUBLE, IN presion DOUBLE,in indice_thw DOUBLE, in lluvia_diaria_24hs DOUBLE, in lluvia_tormenta DOUBLE, in lluvia_mes DOUBLE, in lluvia_anio DOUBLE, in lluvia_hora DOUBLE, in lluvia_dia DOUBLE)
BEGIN
    DECLARE error VARCHAR(255) DEFAULT '';
    DECLARE direcciones_validas VARCHAR(255) DEFAULT 'N,NNE,NE,ENE,E,ESE,SE,SSE,S,SSO,SO,OSO,O,ONO,NO,NNO';

    DECLARE wind_speed_min DOUBLE;
   	DECLARE wind_speed_max DOUBLE;
    DECLARE humidity_min DOUBLE;
    DECLARE humidity_max DOUBLE;
    DECLARE rain_min DOUBLE;
    DECLARE rain_max DOUBLE;
    DECLARE rain_intensity_min DOUBLE;
    DECLARE rain_intensity_max DOUBLE;
    DECLARE temperature_min DOUBLE;
    DECLARE temperature_max DOUBLE;
    DECLARE perceived_temp_min DOUBLE;
    DECLARE perceived_temp_max DOUBLE;
    DECLARE dew_point_min DOUBLE;
    DECLARE dew_point_max DOUBLE;
    DECLARE pressure_min DOUBLE;
    DECLARE pressure_max DOUBLE;
    
    SELECT 
        MAX(IF(name='wind_speed', rank_since, NULL)) AS wind_speed_min,
        MAX(IF(name='wind_speed', rank_until, NULL)) AS wind_speed_max,
        MAX(IF(name='Humidity', rank_since, NULL)) AS humidity_min,
        MAX(IF(name='Humidity', rank_until, NULL)) AS humidity_max,
        MAX(IF(name='rain', rank_since, NULL)) AS rain_min,
        MAX(IF(name='rain', rank_until, NULL)) AS rain_max,
        MAX(IF(name='Intensity rain', rank_since, NULL)) AS rain_intensity_min,
        MAX(IF(name='Intensity rain', rank_until, NULL)) AS rain_intensity_max,
        MAX(IF(name='Temperature', rank_since, NULL)) AS temperature_min,
        MAX(IF(name='Temperature', rank_until, NULL)) AS temperature_max,
        MAX(IF(name='Perceived Temperature', rank_since, NULL)) AS perceived_temp_min,
        MAX(IF(name='Perceived Temperature', rank_until, NULL)) AS perceived_temp_max,
        MAX(IF(name='Dew Point', rank_since, NULL)) AS dew_point_min,
        MAX(IF(name='Dew Point', rank_until, NULL)) AS dew_point_max,
        MAX(IF(name='Pressure', rank_since, NULL)) AS pressure_min,
        MAX(IF(name='Pressure', rank_until, NULL)) AS pressure_max
    INTO
        wind_speed_min, wind_speed_max, humidity_min, humidity_max, rain_min, rain_max, rain_intensity_min, rain_intensity_max, temperature_min, temperature_max, perceived_temp_min, perceived_temp_max, dew_point_min, dew_point_max, pressure_min, pressure_max
    FROM variables WHERE name IN ('wind_speed', 'Humidity', 'rain', 'Intensity rain', 'Temperature', 'Perceived Temperature', 'Dew Point', 'Pressure');
    
    BEGIN
        -- Validar campos de dirección
        IF viento_direccion IS NULL OR FIND_IN_SET(viento_direccion, direcciones_validas) = 0 THEN
            SET error = CONCAT_WS(';', error, CONCAT('Direccion del viento incorrecta, fuera de rango o nulo -> ', IFNULL(viento_direccion, 'NULL')));
        END IF;
        
        IF direccion_maxima IS NULL OR FIND_IN_SET(direccion_maxima, direcciones_validas) = 0 THEN
            SET error = CONCAT_WS(';', error, CONCAT('Direccion maxima incorrecta, fuera de rango o nulo -> ', IFNULL(direccion_maxima, 'NULL')));
        END IF;
        
        -- Validar campos numéricos con rangos
        IF viento_velocidad IS NULL OR NOT (viento_velocidad BETWEEN wind_speed_min AND wind_speed_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Velocidad del viento incorrecta, fuera de rango o nulo -> ', IFNULL(viento_velocidad, 'NULL')));
        END IF;
        
        IF humedad IS NULL OR NOT (humedad BETWEEN humidity_min AND humidity_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Humedad incorrecta, fuera de rango o nulo -> ', IFNULL(humedad, 'NULL')));
        END IF;
        
        IF velocidad_maxima IS NULL OR NOT (velocidad_maxima BETWEEN wind_speed_min AND wind_speed_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Velocidad maxima del viento incorrecta, fuera de rango o nulo -> ', IFNULL(velocidad_maxima, 'NULL')));
        END IF;
        
        IF lluvia IS NULL OR NOT (lluvia BETWEEN rain_min AND rain_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Lluvia incorrecta, fuera de rango o nulo -> ', IFNULL(lluvia, 'NULL')));
        END IF;
        
        IF lluvia_intensidad IS NULL OR NOT (lluvia_intensidad BETWEEN rain_intensity_min AND rain_intensity_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Intensidad de lluvia incorrecta, fuera de rango o nulo -> ', IFNULL(lluvia_intensidad, 'NULL')));
        END IF;
        
        IF temperatura IS NULL OR NOT (temperatura BETWEEN temperature_min AND temperature_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Temperatura incorrecta, fuera de rango o nulo -> ', IFNULL(temperatura, 'NULL')));
        END IF;
        
        IF sensacion_termica IS NULL OR NOT (sensacion_termica BETWEEN perceived_temp_min AND perceived_temp_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Sensacion termica incorrecta, fuera de rango o nulo -> ', IFNULL(sensacion_termica, 'NULL')));
        END IF;
        
        IF punto_rocio IS NULL OR NOT (punto_rocio BETWEEN dew_point_min AND dew_point_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Punto de rocio incorrecta, fuera de rango o nulo -> ', IFNULL(punto_rocio, 'NULL')));
        END IF;
        
        IF presion IS NULL OR NOT (presion BETWEEN pressure_min AND pressure_max) THEN
            SET error = CONCAT_WS(';', error, CONCAT('Presion incorrecta, fuera de rango o nulo -> ', IFNULL(presion, 'NULL')));
        END IF;
    END;

    INSERT INTO stations_raw_data SET
      id_station = id_estacion,
      date = fecha,
      time = hora,
      wind_direction = viento_direccion,
      wind_speed = viento_velocidad,
      humidity = humedad,
      maximum_direction = direccion_maxima,
      maximum_speed = velocidad_maxima,
      rain = lluvia,
      rain_intensity = lluvia_intensidad,
      temperature = temperatura,
      thermal_sensation = sensacion_termica,
      dew_point = punto_rocio,
      bar = presion,
      thw_index = indice_thw,
      24hs_rain = lluvia_diaria_24hs,
      storm_rain = lluvia_tormenta,
      month_rain = lluvia_mes,
      year_rain = lluvia_anio,
      1hour_rain = lluvia_hora,
      daily_rain = lluvia_dia,
      enabled = TRUE,
      error_description = IF(error = '', NULL, TRIM(LEADING ';' FROM error));

    CALL process_data_one_station(1, id_estacion);

    -- Actualizar last_data_update en la tabla stations
    UPDATE stations 
    SET last_data_update = CONCAT(fecha, ' ', hora)
    WHERE id = id_estacion;
END $$
DELIMITER ;

-- SP 4
DELIMITER $$
CREATE PROCEDURE `controlAlertas`()
BEGIN
  DECLARE TURNO_ACTUAL VARCHAR(2);
  DECLARE DIA_ACTUAL VARCHAR(2);
  DECLARE ID_VALIDO INT(1);
  DECLARE ID_ALERTA_VALIDO INT(11);
  
  -- Declaraciones de contadores
  DECLARE CONTADOR_LLUVIA INT DEFAULT 0;
  DECLARE CONTADOR_VIENTO INT DEFAULT 0;

  DECLARE ALERTAS_LLUVIA_VALIDAS CURSOR 
    FOR 
      SELECT SUM(CASE WHEN st.rain >= llv.millimeters THEN 1 ELSE 0 END) AS valido,
             llv.id AS id_alerta 
      FROM LLUVIAS_VALIDAS_POR_DIA_Y_TURNO AS llv
      INNER JOIN stations_data st ON llv.id_station=st.id_station
      WHERE CONCAT(st.date,' ',st.time) BETWEEN SUBTIME(NOW(), (SEC_TO_TIME(llv.interval_minutes*60))) AND NOW()
      GROUP BY llv.id;

  DECLARE VIENTOS_VALIDAS_POR_DIA_Y_TURNO CURSOR 
    FOR 
      SELECT CASE WHEN st.id IS NOT NULL THEN 1 ELSE 0 END AS valido,
             llv.id AS id_alerta 
      FROM VIENTOS_VALIDAS_POR_DIA_Y_TURNO AS llv
      INNER JOIN stations_data st ON llv.id_station=st.id_station
      WHERE st.amount = llv.amount AND st.wind_direction = llv.lst_direction;

  SET TURNO_ACTUAL = (SELECT IF(HOUR(NOW()) BETWEEN 4 AND 11, 'M', IF(HOUR(NOW()) BETWEEN 12 AND 19, 'T', 'N')) AS turno);
  SET DIA_ACTUAL = (SELECT DAYOFWEEK(NOW()) AS dia);

  -- buscamos alerta de lluvia en base al dia y turno
  DROP TABLE IF EXISTS LLUVIAS_VALIDAS_POR_DIA_Y_TURNO;
  CREATE TEMPORARY TABLE LLUVIAS_VALIDAS_POR_DIA_Y_TURNO (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_station INT,
    id_user INT,
    lst_days VARCHAR(255),
    lst_stripe VARCHAR(255),
    interval_minutes INT,
    millimeters DECIMAL(10, 2)
  ) SELECT a.id, id_station, id_user, lst_days, lst_stripe, interval_minutes, millimeters 
  FROM rains_alert ra INNER JOIN alerts a ON ra.id = a.id
  WHERE lst_days LIKE CONCAT('%', DIA_ACTUAL, '%')
   AND lst_stripe LIKE CONCAT('%', TURNO_ACTUAL, '%')
   AND a.enabled = TRUE;

  -- buscamos alerta de viento en base al dia y turno
  DROP TABLE IF EXISTS VIENTOS_VALIDAS_POR_DIA_Y_TURNO;
  CREATE TEMPORARY TABLE VIENTOS_VALIDAS_POR_DIA_Y_TURNO (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_station INT,
    id_user INT,
    lst_days VARCHAR(255),
    lst_stripe VARCHAR(255),
    amount DECIMAL(10, 2),
    lst_direction VARCHAR(255)
  ) SELECT a.id, id_station, id_user, lst_days, lst_stripe, amount, lst_direction 
  FROM winds_alert wa INNER JOIN alerts a ON wa.id = a.id
  WHERE lst_days LIKE CONCAT('%', DIA_ACTUAL, '%')
   AND lst_stripe LIKE CONCAT('%', TURNO_ACTUAL, '%')
   AND a.enabled = TRUE;

  -- Verificar si hay registros para procesar alertas de lluvia
  SELECT COUNT(*) INTO CONTADOR_LLUVIA FROM LLUVIAS_VALIDAS_POR_DIA_Y_TURNO;
  IF CONTADOR_LLUVIA > 0 THEN
      OPEN ALERTAS_LLUVIA_VALIDAS;
      LOOP 
          FETCH ALERTAS_LLUVIA_VALIDAS INTO ID_VALIDO, ID_ALERTA_VALIDO;
          IF ID_VALIDO > 0 THEN
              CALL controlAlertasLog(ID_ALERTA_VALIDO);
          END IF;
      END LOOP;  
      CLOSE ALERTAS_LLUVIA_VALIDAS;
  END IF;

  -- Verificar si hay registros para procesar alertas de viento
  SELECT COUNT(*) INTO CONTADOR_VIENTO FROM VIENTOS_VALIDAS_POR_DIA_Y_TURNO;
  IF CONTADOR_VIENTO > 0 THEN
      OPEN VIENTOS_VALIDAS_POR_DIA_Y_TURNO;
      LOOP 
          FETCH VIENTOS_VALIDAS_POR_DIA_Y_TURNO INTO ID_VALIDO, ID_ALERTA_VALIDO;
          IF ID_VALIDO > 0 THEN
              CALL controlAlertasLog(ID_ALERTA_VALIDO);
          END IF;
      END LOOP;  
      CLOSE VIENTOS_VALIDAS_POR_DIA_Y_TURNO;
  END IF;
END $$
DELIMITER ;

-- SP 5
DELIMITER $$
CREATE PROCEDURE `controlAlertasLog`(IN ID_ALERTA INT)
BEGIN
  DECLARE ENVIADO INT(1) DEFAULT 1;
  SET ENVIADO = (SELECT COUNT(*) AS cantidad FROM alerts_log al
    WHERE id_alert = ID_ALERTA AND sent_at > (SUBTIME(NOW(), (SEC_TO_TIME(SEC_TO_TIME((SELECT frequency FROM alerts a 
    INNER JOIN frequencies f ON f.id=a.id_frequency
    WHERE a.id = ID_ALERTA)*60))))));
    
    IF (ENVIADO < 1) 
    THEN
    INSERT INTO alerts_log (resolved, resolved_at, triggered_on, id_alert) VALUES(
        TRUE,NOW(),NOW(),ID_ALERTA);
    END IF;
END $$
DELIMITER ;
