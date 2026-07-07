package com.duoc.consumidor.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.consumidor.dto.ResumenInscripcionResponse;
import com.duoc.consumidor.entity.ResumenInscripcion;
import com.duoc.consumidor.repository.ResumenInscripcionRepository;
import com.duoc.consumidor.service.ResumenInscripcionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumenInscripcionServiceImpl implements ResumenInscripcionService {

	private final ResumenInscripcionRepository resumenInscripcionRepository;

	@Override
	public List<ResumenInscripcionResponse> listar() {
		return resumenInscripcionRepository.findAll()
				.stream()
				.map(this::toResponse)
				.toList();
	}

	private ResumenInscripcionResponse toResponse(ResumenInscripcion resumen) {
		return new ResumenInscripcionResponse(
				resumen.getId(),
				resumen.getInscripcionId(),
				resumen.getNombreAlumno(),
				resumen.getCorreoAlumno(),
				resumen.getNombreCurso(),
				resumen.getFechaInscripcion(),
				resumen.getEstadoInscripcion(),
				resumen.getFechaProcesamiento(),
				resumen.getOrigen());
	}
}
