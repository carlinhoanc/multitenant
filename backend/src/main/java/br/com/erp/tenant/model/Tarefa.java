package br.com.erp.tenant.model;


import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tarefa")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private CategoriaTarefa categoria;
    
    private String descricao;
    
    @ManyToOne
    @JoinColumn(name = "criador_id")
    private UsuarioTenant criador;
    
    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private UsuarioTenant responsavel;
    
    private String statusTarefa;
     
    private Instant criadoEm ;
    
    private Instant atualizadoEm;
    
    private Boolean ativo;

    @Column(name = "visibilidade")
    private String visibilidade; // Enum ou string: ATRIBUIDO, CRIADOR, GRUPO, TODOS

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public CategoriaTarefa getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaTarefa categoria) {
		this.categoria = categoria;
	}

	public String getVisibilidade() {
		return visibilidade;
	}

	public void setVisibilidade(String visibilidade) {
		this.visibilidade = visibilidade;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public UsuarioTenant  getCriador() {
		return criador;
	}

	public void setCriador(UsuarioTenant  criador) {
		this.criador = criador;
	}

	public UsuarioTenant  getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(UsuarioTenant  responsavel) {
		this.responsavel = responsavel;
	}

	public String getStatusTarefa() {
		return statusTarefa;
	}

	public void setStatusTarefa(String statusTarefa) {
		this.statusTarefa = statusTarefa;
	}

	public Instant getCriadoEm() {
		return criadoEm;
	}

	public void setCriadoEm(Instant criadoEm) {
		this.criadoEm = criadoEm;
	}

	public Instant getAtualizadoEm() {
		return atualizadoEm;
	}

	public void setAtualizadoEm(Instant atualizadoEm) {
		this.atualizadoEm = atualizadoEm;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
	
	public String getStatus() {

		if(getAtivo().equals(Boolean.TRUE)) {
		
			return "Ativo";
		}
		
		return "Inativo";
	}
	
}