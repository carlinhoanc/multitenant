package br.com.erp.tenant.dto;

import java.time.LocalDateTime;

public record UsuarioContaFilterRequest(
		String nome,
	    Boolean status,
	    LocalDateTime dataInicio,
        LocalDateTime dataFim,
	    int page,
	    int size
		) {}
