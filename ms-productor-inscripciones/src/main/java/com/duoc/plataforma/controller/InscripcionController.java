package com.duoc.plataforma.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.plataforma.dto.InscripcionRequest;
import com.duoc.plataforma.dto.InscripcionResponse;
import com.duoc.plataforma.service.InscripcionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/inscripciones")
@RequiredArgsConstructor
public class InscripcionController {

	private final InscripcionService inscripcionService;

	@PostMapping
	public ResponseEntity<InscripcionResponse> crear(@Valid @RequestBody InscripcionRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(inscripcionService.crear(request));
	}

	@GetMapping
	public ResponseEntity<List<InscripcionResponse>> listar() {
		return ResponseEntity.ok(inscripcionService.listar());
	}

	@GetMapping("/{id}")
	public ResponseEntity<InscripcionResponse> buscarPorId(@PathVariable Long id) {
		return ResponseEntity.ok(inscripcionService.buscarPorId(id));
	}
}
