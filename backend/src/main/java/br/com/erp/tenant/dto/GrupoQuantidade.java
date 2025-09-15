package br.com.erp.tenant.dto;

import br.com.erp.tenant.model.CategoriaTarefa;
import br.com.erp.tenant.model.Tarefa;
import br.com.erp.tenant.model.UsuarioTenant;

public class GrupoQuantidade {
	
	
	private String nome;
	private Long total;
	
	public GrupoQuantidade(UsuarioTenant user, Long total) {
		super();
		this.total = total;
		this.nome = user.getNome();
	}
	
	public GrupoQuantidade(CategoriaTarefa categoria, Long total) {
		super();
		this.total = total;
		this.nome = categoria.getNome();
	}
	
	public GrupoQuantidade(Tarefa tarefa, Long total) {
		super();
		this.total = total;
		this.nome = setStatus(tarefa.getAtivo());
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public Long getTotal() {
		return total;
	}
	
	public void setTotal(Long total) {
		this.total = total;
	}

	public String setStatus(Boolean ativo) {
		
		if(ativo.equals(Boolean.TRUE)) {
			
			return "Ativo";
		}
		
		return "Inativo";
	}
	
}