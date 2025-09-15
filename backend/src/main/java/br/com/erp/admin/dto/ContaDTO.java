package br.com.erp.admin.dto;

import java.time.Instant;

import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.Usuarios;

public class ContaDTO {
	
	private Long id;
	private Boolean status;
    private Boolean lixeira;
    private String nome;
    private Instant dataAtivacao;
    private Instant dataCancelamento;
    private Integer quantidadeUsuarios;
    private String email;
    private String criadoPor;
    
	public ContaDTO(Long id, Boolean status, Boolean lixeira, String nome, Instant dataAtivacao,
			Instant dataCancelamento, Integer quantidadeUsuarios, String email, Usuarios usuario) {
		super();
		this.id = id;
		this.status = status;
		this.lixeira = lixeira;
		this.nome = nome;
		this.dataAtivacao = dataAtivacao;
		this.dataCancelamento = dataCancelamento;
		this.quantidadeUsuarios = quantidadeUsuarios;
		this.email = email;
	}
	
    
	public ContaDTO(Contas conta) {
		super();
		setCriadoPor(conta.getCriadoPor().getNome(),conta.getCriadoPor().getSobrenome(),conta.getCriadoPor().getNomeSocial());
		this.id = conta.getId();
		this.status = conta.getStatus();
		this.lixeira = conta.getLixeira();
		this.nome = conta.getNome();
		this.dataAtivacao = conta.getDataAtivacao();
		this.dataCancelamento = conta.getDataCancelamento();
		this.quantidadeUsuarios = conta.getQuantidadeUsuarios();
		this.email = conta.getEmail();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public Boolean getLixeira() {
		return lixeira;
	}

	public void setLixeira(Boolean lixeira) {
		this.lixeira = lixeira;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Instant getDataAtivacao() {
		return dataAtivacao;
	}

	public void setDataAtivacao(Instant dataAtivacao) {
		this.dataAtivacao = dataAtivacao;
	}

	public Instant getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Instant dataCancelamento) {
		this.dataCancelamento = dataCancelamento;
	}

	public Integer getQuantidadeUsuarios() {
		return quantidadeUsuarios;
	}

	public void setQuantidadeUsuarios(Integer quantidadeUsuarios) {
		this.quantidadeUsuarios = quantidadeUsuarios;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCriadoPor() {
		return criadoPor;
	}

	public void setCriadoPor(String nome, String sobrenome, String nomeSocial) {
		
		this.criadoPor = nome;
		if(sobrenome != null) {
			this.criadoPor = nome  + " " + sobrenome;
		} else if(nomeSocial != null) {
			this.criadoPor = nome + " " + nomeSocial;
		}
	}
}
