package com.duoc.plataforma.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inscripciones")
public class Inscripcion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 120)
	private String nombreAlumno;

	@Column(nullable = false, length = 150)
	private String correoAlumno;

	@Column(nullable = false, length = 150)
	private String nombreCurso;

	@Column(nullable = false)
	private LocalDateTime fechaInscripcion;

	@Column(nullable = false, length = 30)
	private String estado;
}
