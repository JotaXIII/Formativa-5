package com.duoc.consumidor.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "resumenes_inscripcion")
public class ResumenInscripcion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@Column(nullable = false)
	private Long inscripcionId;

	@NotNull
	@Size(max = 120)
	@Column(nullable = false, length = 120)
	private String nombreAlumno;

	@NotNull
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private String correoAlumno;

	@NotNull
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private String nombreCurso;

	@NotNull
	@Column(nullable = false)
	private LocalDateTime fechaInscripcion;

	@NotNull
	@Size(max = 30)
	@Column(nullable = false, length = 30)
	private String estadoInscripcion;

	@NotNull
	@Column(nullable = false)
	private LocalDateTime fechaProcesamiento;

	@NotNull
	@Size(max = 50)
	@Column(nullable = false, length = 50)
	private String origen;
}
