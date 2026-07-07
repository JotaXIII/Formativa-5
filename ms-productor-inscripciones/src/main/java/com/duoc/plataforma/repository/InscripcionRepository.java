package com.duoc.plataforma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.plataforma.entity.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

	boolean existsByCorreoAlumnoIgnoreCaseAndNombreCursoIgnoreCase(String correoAlumno, String nombreCurso);
}
