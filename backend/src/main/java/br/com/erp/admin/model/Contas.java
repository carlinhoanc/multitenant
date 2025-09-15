package br.com.erp.admin.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import br.com.erp.util.SchemaUtil;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contas", schema = "admin")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Contas {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "contas_seq")
	@SequenceGenerator(name = "contas_seq", sequenceName = "contas_id_seq", allocationSize = 1)
	private Long id;
	
	private Boolean status;
	
	@Column(columnDefinition = "boolean default false")
	private Boolean lixeira;
	
	private String nome;
	
	@CreationTimestamp
	@Column(name = "data_ativacao")
	private Instant dataAtivacao;
	
	@CreationTimestamp
	@Column(name = "data_cancelamento")
	private Instant dataCancelamento;
	
	@Column(name = "quantidade_usuarios")
	private Integer quantidadeUsuarios;
	
	private String email;
	
	private String logo;
	
	@Column(name = "schema_name")
    private String schemaName;
	
	@ManyToOne
	@JoinColumn(name = "criado_por")
	private Usuarios criadoPor;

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

	public String getLogo() {
		return logo;
	}

	public void setLogo(String logo) {
		this.logo = logo;
	}

	public Boolean getLixeira() {
		return lixeira;
	}

	public void setLixeira(Boolean lixeira) {
		this.lixeira = lixeira;
	}

	public Usuarios getCriadoPor() {
		return criadoPor;
	}

	public void setCriadoPor(Usuarios criadoPor) {
		this.criadoPor = criadoPor;
	}

	public String getSchemaName() {
		return SchemaUtil.sanitize("conta_" + getNome() + "_" + getId());
	}

	public void setSchemaName(String schemaName) {
		this.schemaName = schemaName;
	}
}
