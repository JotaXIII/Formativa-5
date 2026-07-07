package com.duoc.plataforma.service;

import java.util.List;

import com.duoc.plataforma.dto.InscripcionRequest;
import com.duoc.plataforma.dto.InscripcionResponse;

public interface InscripcionService {

	InscripcionResponse crear(InscripcionRequest request);

	List<InscripcionResponse> listar();

	InscripcionResponse buscarPorId(Long id);
}
