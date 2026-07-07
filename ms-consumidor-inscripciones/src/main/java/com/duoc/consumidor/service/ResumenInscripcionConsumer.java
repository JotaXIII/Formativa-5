package com.duoc.consumidor.service;

import java.time.LocalDateTime;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.dao.DataAccessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.duoc.consumidor.dto.ResumenInscripcionMessage;
import com.duoc.consumidor.entity.ResumenInscripcion;
import com.duoc.consumidor.repository.ResumenInscripcionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumenInscripcionConsumer {

	private static final Logger LOGGER = LoggerFactory.getLogger(ResumenInscripcionConsumer.class);
	private static final String ORIGEN_RABBITMQ = "RABBITMQ";

	private final ResumenInscripcionRepository resumenInscripcionRepository;

	@RabbitListener(queues = "${app.rabbitmq.queue}")
	public void consumirResumen(ResumenInscripcionMessage message) {
		try {
			ResumenInscripcion resumen = new ResumenInscripcion();
			resumen.setInscripcionId(message.getInscripcionId());
			resumen.setNombreAlumno(message.getNombreAlumno());
			resumen.setCorreoAlumno(message.getCorreoAlumno());
			resumen.setNombreCurso(message.getNombreCurso());
			resumen.setFechaInscripcion(message.getFechaInscripcion());
			resumen.setEstadoInscripcion(message.getEstado());
			resumen.setFechaProcesamiento(LocalDateTime.now());
			resumen.setOrigen(ORIGEN_RABBITMQ);

			resumenInscripcionRepository.save(resumen);
		} catch (DataAccessException exception) {
			LOGGER.error("Error de persistencia al procesar mensaje RabbitMQ", exception);
		} catch (RuntimeException exception) {
			LOGGER.error("Error no controlado al procesar mensaje RabbitMQ", exception);
		}
	}
}
