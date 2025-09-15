package br.com.erp.admin.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "conta_usuario", schema = "admin")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ContaUsuario {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "conta_usuario_seq")
	@SequenceGenerator(name = "conta_usuario_seq", sequenceName = "admin.conta_usuario_id_seq", allocationSize = 1)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	
	private Boolean status;
		
	@ManyToOne
	@JoinColumn(name = "usuario_id")
	private Usuarios usuario;
	
	@ManyToOne
	@JoinColumn(name = "conta_id")
	private Contas conta; 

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

	public Usuarios getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuarios usuario) {
		this.usuario = usuario;
	}

	public Contas getConta() {
		return conta;
	}

	public void setConta(Contas conta) {
		this.conta = conta;
	}
	
	
}
