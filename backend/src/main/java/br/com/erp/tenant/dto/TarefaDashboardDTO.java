package br.com.erp.tenant.dto;

import java.util.List;

public record TarefaDashboardDTO(
	    List<GrupoQuantidade> porCategoria,
	    List<GrupoQuantidade> porUsuario,
	    List<GrupoQuantidade> porStatus
) {}

