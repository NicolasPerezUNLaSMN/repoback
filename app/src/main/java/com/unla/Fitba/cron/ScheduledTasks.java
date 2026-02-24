package com.unla.Fitba.cron;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.unla.Fitba.dtos.AlertLogDto;
import com.unla.Fitba.dtos.UserDTO;
import com.unla.Fitba.entities.AlertLog;
import com.unla.Fitba.entities.RainAlert;
import com.unla.Fitba.entities.WindAlert;
import com.unla.Fitba.services.IAlertLogService;
import com.unla.Fitba.services.IAlertService;
import com.unla.Fitba.services.IEmailService;
import com.unla.Fitba.services.IRainAlertService;
import com.unla.Fitba.services.IWindAlertService;

@Component
@EnableScheduling
public class ScheduledTasks {

	protected static final Logger logger = LogManager.getLogger(ScheduledTasks.class);

	@Autowired
	private IAlertLogService alertLogService;

	@Autowired
	private IRainAlertService rainAlertService;

	@Autowired
	private IWindAlertService windAlertService;

	@Autowired
	private IEmailService emailService;

	@Autowired
	private IAlertService alertService;

	// @Scheduled(cron ="0 0 * * * *") //Every day
	@Scheduled(cron = "0 * * ? * *") // Every minute
	public void procesoControlAlertas() {
		System.out.println("[ Ejecutando cron de control de alertas... ]");
		alertService.procesoControlAlertas();
	}

	@Scheduled(cron = "5 * * ? * *")
	public void sendTriggeredAlerts() throws IOException, URISyntaxException {
		System.out.println("[ Ejecutando cron de envio de alertas... ]");
		List<AlertLogDto> alertsLogsDTOs = alertLogService.findBySentFalseAndSentAtIsNull();

		for (AlertLogDto alertLogDto : alertsLogsDTOs) {
			try {
				RainAlert rainAlert = rainAlertService.findById(alertLogDto.getAlert().getId());
				if (rainAlert != null) {
					this._sendRainAlertEmail(alertLogDto, rainAlert);
				} else {
					WindAlert windAlert = windAlertService.findById(alertLogDto.getAlert().getId());
					this._sendWindAlertEmail(alertLogDto, windAlert);
				}
				this._setAlertLogSent(alertLogDto);

			} catch (IOException e) {
				logger.error("Metodo: sendTriggeredAlerts (CRON) - Ocurrio un error al traer el archivo template: "
						+ e.getMessage());
			} catch (URISyntaxException e) {
				logger.error(
						"Metodo: sendTriggeredAlerts (CRON) - Ocurrio un error al convertir el archivo template a string: "
								+ e.getMessage());
			}
		}
	}

	private void _sendRainAlertEmail(AlertLogDto alertLogDto, RainAlert rainAlert)
			throws IOException, URISyntaxException {
		String fileString = new String(Files.readAllBytes(
				Paths.get(getClass().getResource("/emails_templates/rain_alert_body_email.txt").toURI())));
		// reemplazo comodines del template por valores reales
		String emailBody = StringUtils.replaceEach(fileString, new String[] { "@@@tiempo@@@", "@@@limite@@@" },
				new String[] { String.valueOf(rainAlert.getIntervalMinutes()),
						String.valueOf(rainAlert.getMillimeters()) });
		Set<UserDTO> usuarios = alertLogDto.getAlert().getUsers();
		logger.info("envio emails");
		usuarios.stream().forEach(usuario -> {
			emailService.sendEmail(emailBody, usuario.getEmail(), "Alerta del Sistema FITBA por Lluvias");
		});

	}

	private void _sendWindAlertEmail(AlertLogDto alertLogDto, WindAlert windAlert)
			throws IOException, URISyntaxException {
		String fileString = new String(Files.readAllBytes(
				Paths.get(getClass().getResource("/emails_templates/wind_alert_body_email.txt").toURI())));
		String emailBody = StringUtils.replaceEach(fileString, new String[] { "@@@direccion@@@", "@@@velocidad@@@" },
				new String[] { windAlert.getLstDirection(), String.valueOf(windAlert.getAmount()) });
		Set<UserDTO> usuarios = alertLogDto.getAlert().getUsers();
		logger.info("envio emails alerta de viento...");
		usuarios.stream().forEach(usuario -> {
			emailService.sendEmail(emailBody, usuario.getEmail(), "Alerta del Sistema FITBA por Viento");
		});

	}

	private void _setAlertLogSent(AlertLogDto alertLogDto) {
		AlertLog alertLog = alertLogService.findById(alertLogDto.getId());
		alertLog.setSent(true);
		alertLog.setSentAt(LocalDateTime.now());
		alertLogService.save(alertLog);
	}

}
