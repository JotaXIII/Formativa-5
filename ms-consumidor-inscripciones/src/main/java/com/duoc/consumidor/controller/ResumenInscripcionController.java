package com.duoc.consumidor.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.consumidor.dto.ResumenInscripcionResponse;
import com.duoc.consumidor.service.ResumenInscripcionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/resumenes-inscripcion")
@RequiredArgsConstructor
public class ResumenInscripcionController {

	private final ResumenInscripcionService resumenInscripcionService;

	@GetMapping
	public ResponseEntity<List<ResumenInscripcionResponse>> listar() {
		return ResponseEntity.ok(resumenInscripcionService.listar());
	}
}
