package com.duoc.plataforma.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionRequest {

	@NotBlank(message = "El nombre del alumno es obligatorio")
	@Size(max = 120, message = "El nombre del alumno no puede superar 120 caracteres")
	private String nombreAlumno;

	@NotBlank(message = "El correo es obligatorio")
	@Email(message = "El correo debe tener un formato valido")
	@Size(max = 150, message = "El correo no puede superar 150 caracteres")
	private String correoAlumno;

	@NotBlank(message = "El nombre del curso es obligatorio")
	@Size(max = 150, message = "El nombre del curso no puede superar 150 caracteres")
	private String nombreCurso;
}
