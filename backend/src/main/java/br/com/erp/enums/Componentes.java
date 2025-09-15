package br.com.erp.enums;

public enum Componentes {

	TAREFAS("tarefas"),
	CATEGORIA_TAREFAS("categoria_tarefas"),
	USUAIROS("usuairos"),
	GRUPOS("grupos"),
	EMPRESA("empresa");

	private final String descricao;

	private Componentes(String descricao) {
		this.descricao = descricao;
	}

    public String getDescricao() {
        return descricao;
    }
}
