package br.com.erp.tenant.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categoria_tarefa")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CategoriaTarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    
    private Boolean ativo;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
    
}