package br.com.erp.admin.dto;

import java.time.LocalDate;

public record UsuarioAdminFilterRequest(
		String nome,
	    Boolean status,
	    LocalDate dataInicio,
	    LocalDate dataFim,
	    int page,
	    int size
		) {

}
