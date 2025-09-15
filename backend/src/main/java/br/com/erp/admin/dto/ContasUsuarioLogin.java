package br.com.erp.admin.dto;

public class ContasUsuarioLogin {

	private String schema;
	
	private String conta;

	public String getSchema() {
		return schema;
	}

	public void setSchema(String schema) {
		this.schema = schema;
	}

	public String getConta() {
		return conta;
	}

	public void setConta(String conta) {
		this.conta = conta;
	}

	public ContasUsuarioLogin(String schema, String conta) {
		this.schema = schema;
		this.conta = conta;
	}
}
