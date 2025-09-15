package br.com.erp.admin.dto;

import java.time.Instant;

import br.com.erp.admin.model.GrupoAcessos;

public class UsuarioAdminListDTO {

	private Long id;
	private String nome;
	private String sobrenome;
	private String nomeSocial;
	private String email;
	private Boolean ehAdministrador;
	private Boolean status; 
	private String tipoAcesso;
	private Long tipoAcessoId;
	private Instant dataAtivacao;
	private Instant dataCancelamento;
	private String nomeCompleto;

	public UsuarioAdminListDTO(Long id, String nome, String sobrenome, String nomeSocial, String email,
			Boolean administrador, Boolean status, GrupoAcessos grupoacesso, Instant dataAtivacao, Instant dataCancelamento) {
		super();
		
		setNomeCompleto(nome, sobrenome, nomeSocial);
		
		this.id = id;
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.nomeSocial = nomeSocial;
		this.email = email;
		this.ehAdministrador = administrador;
		this.status = status;
		this.tipoAcesso = grupoacesso.getTipo();
		this.tipoAcessoId = grupoacesso.getId();
		this.dataAtivacao = dataAtivacao;
		this.dataCancelamento = dataCancelamento;
		this.nomeCompleto = getNomeCompleto();
	}

	public String getTipoAcesso() {
		return tipoAcesso;
	}

	public void setTipoAcesso(String tipoAcesso) {
		this.tipoAcesso = tipoAcesso;
	}
	
	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nome, String sobrenome, String nomeSocial) {
		
		this.nomeCompleto = nome;
		if(sobrenome != null) {
			this.nomeCompleto = nome  + " " + sobrenome;
		} else if(nomeSocial != null) {
			this.nomeCompleto = nome + " " + nomeSocial;
		}
	}

	public Instant getDataAtivacao() {
		return dataAtivacao;
	}
	
	public Instant getDataCancelamento() {
		return dataCancelamento;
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

	public String getSobrenome() {
		return sobrenome;
	}

	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}

	public String getNomeSocial() {
		return nomeSocial;
	}

	public void setNomeSocial(String nomeSocial) {
		this.nomeSocial = nomeSocial;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
	public Boolean getEhAdministrador() {
		return ehAdministrador;
	}

	public void setEhAdministrador(Boolean ehAdministrador) {
		this.ehAdministrador = ehAdministrador;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public void setDataAtivacao(Instant dataAtivacao) {
		this.dataAtivacao = dataAtivacao;
	}

	public void setDataCancelamento(Instant dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}

	public Long getTipoAcessoId() {
		return tipoAcessoId;
	}

	public void setTipoAcessoId(Long tipoAcessoId) {
		this.tipoAcessoId = tipoAcessoId;
	}
	
}
