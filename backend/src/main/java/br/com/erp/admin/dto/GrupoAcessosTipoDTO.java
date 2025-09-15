package br.com.erp.admin.dto;

import br.com.erp.admin.model.GrupoAcessos;

public class GrupoAcessosTipoDTO {

	private String tipo;
	
	public GrupoAcessosTipoDTO(GrupoAcessos grupoAcesso) {
		super();
		this.tipo = grupoAcesso.getTipo();
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
}
