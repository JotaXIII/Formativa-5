package com.duoc.plataforma.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.duoc.plataforma.dto.InscripcionRequest;
import com.duoc.plataforma.dto.InscripcionResponse;
import com.duoc.plataforma.dto.ResumenInscripcionMessage;
import com.duoc.plataforma.entity.Inscripcion;
import com.duoc.plataforma.exception.InscripcionDuplicadaException;
import com.duoc.plataforma.exception.RecursoNoEncontradoException;
import com.duoc.plataforma.repository.InscripcionRepository;
import com.duoc.plataforma.service.InscripcionService;
import com.duoc.plataforma.service.ResumenInscripcionProducer;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InscripcionServiceImpl implements InscripcionService {

	private final InscripcionRepository inscripcionRepository;
	private final ResumenInscripcionProducer resumenInscripcionProducer;

	@Override
	public InscripcionResponse crear(InscripcionRequest request) {
		String nombreAlumno = request.getNombreAlumno().trim();
		String correoAlumno = request.getCorreoAlumno().trim();
		String nombreCurso = request.getNombreCurso().trim();

		boolean existeInscripcion = inscripcionRepository
				.existsByCorreoAlumnoIgnoreCaseAndNombreCursoIgnoreCase(correoAlumno, nombreCurso);

		if (existeInscripcion) {
			throw new InscripcionDuplicadaException("El alumno ya esta inscrito en este curso");
		}

		Inscripcion inscripcion = new Inscripcion();
		inscripcion.setNombreAlumno(nombreAlumno);
		inscripcion.setCorreoAlumno(correoAlumno);
		inscripcion.setNombreCurso(nombreCurso);
		inscripcion.setFechaInscripcion(LocalDateTime.now());
		inscripcion.setEstado("REGISTRADA");

		Inscripcion inscripcionGuardada = inscripcionRepository.save(inscripcion);
		resumenInscripcionProducer.enviar(toMessage(inscripcionGuardada));

		return toResponse(inscripcionGuardada);
	}

	@Override
	public List<InscripcionResponse> listar() {
		return inscripcionRepository.findAll()
				.stream()
				.map(this::toResponse)
				.toList();
	}

	@Override
	public InscripcionResponse buscarPorId(Long id) {
		Inscripcion inscripcion = inscripcionRepository.findById(id)
				.orElseThrow(() -> new RecursoNoEncontradoException("Inscripcion no encontrada con id: " + id));

		return toResponse(inscripcion);
	}

	private InscripcionResponse toResponse(Inscripcion inscripcion) {
		return new InscripcionResponse(
				inscripcion.getId(),
				inscripcion.getNombreAlumno(),
				inscripcion.getCorreoAlumno(),
				inscripcion.getNombreCurso(),
				inscripcion.getFechaInscripcion(),
				inscripcion.getEstado());
	}

	private ResumenInscripcionMessage toMessage(Inscripcion inscripcion) {
		return new ResumenInscripcionMessage(
				inscripcion.getId(),
				inscripcion.getNombreAlumno(),
				inscripcion.getCorreoAlumno(),
				inscripcion.getNombreCurso(),
				inscripcion.getFechaInscripcion(),
				inscripcion.getEstado());
	}
}
