package br.com.erp.enums;

public enum GrupoAcesso {
	   
	ADMINISTRADOR("administrador"),
	INTEGRADOR("integrador"),
	COLABORADOR("colaborador"),
	USER_ADMIN("usuario_admin"),
	USER("usuario");
	
	private final String descricao;

	private GrupoAcesso(String descricao) {
		this.descricao = descricao;
	}

    public String getDescricao() {
        return descricao;
    }
}
