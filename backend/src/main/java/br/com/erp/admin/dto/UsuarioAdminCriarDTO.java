package br.com.erp.admin.dto;

import java.time.Instant;

public record UsuarioAdminCriarDTO (
		Long id,
		String nome,
		String senha,
		String sobrenome,
		String nomeSocial,
		String email,
		Boolean administrador,
		Boolean status,
		Long grupoAcesso,
		Instant dataAtivacao,
		Instant dataCancelamento		
) {
	
}

