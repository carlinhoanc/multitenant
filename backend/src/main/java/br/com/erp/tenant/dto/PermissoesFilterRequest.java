package br.com.erp.tenant.dto;

public record PermissoesFilterRequest(
		String componente,
		Boolean criar,
	    Boolean atualizar,
	    Boolean ver,
	    Boolean excluir
		) {}