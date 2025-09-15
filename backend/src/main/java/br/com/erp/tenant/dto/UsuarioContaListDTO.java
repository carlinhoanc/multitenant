package br.com.erp.tenant.dto;

import java.time.Instant;

import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.UsuarioTenant;

public class UsuarioContaListDTO {

	private Long id;
	private String nome;
	private String email;
	private Boolean status; 
	private String tipoAcesso;
	private Long tipoAcessoId;
	private Instant criadoEm;
	private Instant dataCancelamento;
	
	public UsuarioContaListDTO(Long id, String nome, String email, Boolean status, GrupoAcessoTenant grupoacesso, Instant criadoEm) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.status = status;
		this.tipoAcesso = grupoacesso.getNome();
		this.tipoAcessoId = grupoacesso.getId();
		this.criadoEm = criadoEm;
	}
	
	public UsuarioContaListDTO(UsuarioTenant user) {
		super();
		this.id = user.getId();
		this.nome = user.getNome();
		this.email = user.getEmail();
		this.status = user.getAtivo();
		this.tipoAcesso = user.getGrupoAcesso().getNome();
		this.tipoAcessoId = user.getGrupoAcesso().getId();
		this.criadoEm = user.getCriadoEm();
		this.dataCancelamento = user.getDataCancelamento(); 
	}

	public String getTipoAcesso() {
		return tipoAcesso;
	}

	public void setTipoAcesso(String tipoAcesso) {
		this.tipoAcesso = tipoAcesso;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public Long getTipoAcessoId() {
		return tipoAcessoId;
	}

	public void setTipoAcessoId(Long tipoAcessoId) {
		this.tipoAcessoId = tipoAcessoId;
	}

	public Instant getCriadoEm() {
		return criadoEm;
	}

	public void setCriadoEm(Instant criadoEm) {
		this.criadoEm = criadoEm;
	}

	public Instant getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Instant dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}
	
}
