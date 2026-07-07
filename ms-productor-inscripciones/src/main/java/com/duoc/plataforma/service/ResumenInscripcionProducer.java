package com.duoc.plataforma.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.duoc.plataforma.dto.ResumenInscripcionMessage;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumenInscripcionProducer {

	private final RabbitTemplate rabbitTemplate;

	@Value("${app.rabbitmq.exchange}")
	private String exchange;

	@Value("${app.rabbitmq.routing-key}")
	private String routingKey;

	public void enviar(ResumenInscripcionMessage message) {
		rabbitTemplate.convertAndSend(exchange, routingKey, message);
	}
}
