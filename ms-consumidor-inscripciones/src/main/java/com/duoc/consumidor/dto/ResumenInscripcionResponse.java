package com.duoc.consumidor.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumenInscripcionResponse {

	private Long id;
	private Long inscripcionId;
	private String nombreAlumno;
	private String correoAlumno;
	private String nombreCurso;
	private LocalDateTime fechaInscripcion;
	private String estadoInscripcion;
	private LocalDateTime fechaProcesamiento;
	private String origen;
}
