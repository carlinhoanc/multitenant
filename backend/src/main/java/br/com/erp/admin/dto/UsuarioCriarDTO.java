package br.com.erp.admin.dto;

public record UsuarioCriarDTO (
		String nome,
		String email, 
		String senha,
		Long grupoDeAcesso
		) {

}
