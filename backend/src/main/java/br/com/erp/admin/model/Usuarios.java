package br.com.erp.admin.model;

import java.time.Instant;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.security.crypto.password.PasswordEncoder;

import br.com.erp.dto.LoginRequest;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios", schema = "admin")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Usuarios {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuarios_seq")
	@SequenceGenerator(name = "usuarios_seq", sequenceName = "admin.usuarios_id_seq", allocationSize = 1)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	
	private String nome;
	
	private String senha;
	
	private String sobrenome;
	
	@Column(name = "nome_social")
	private String nomeSocial;
	
	@Column(unique = true)
	private String email;
	
	private String foto;
	
	private Boolean administrador;
	
	private Boolean status;
	
	@ManyToOne
	@JoinColumn(name = "grupo_acesso_id")
	private GrupoAcessos grupoAcesso;
	
	@CreationTimestamp
	@Column(name = "data_ativacao")
	private Instant dataAtivacao;
	
	@Column(name = "data_cancelamento")
	private Instant dataCancelamento;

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

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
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

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public Boolean getAdministrador() {
		return administrador;
	}

	public void setAdministrador(Boolean administrador) {
		this.administrador = administrador;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public GrupoAcessos getGrupoAcesso() {
		return grupoAcesso;
	}

	public void setGrupoAcesso(GrupoAcessos grupoAcesso) {
		this.grupoAcesso = grupoAcesso;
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

	public boolean isLoginorrect(LoginRequest loginRequest, PasswordEncoder passwordEncoder) {
		
		return passwordEncoder.matches(loginRequest.password(), this.senha);		 
	}
	
	public String getEhAdministrador() {
		
		if(getAdministrador() == Boolean.TRUE) {
			
			return "Administrador";
		}
		
		return "Usuario";
	}

	public String getAtivo() {
		
		if(getStatus() == Boolean.TRUE) {
			
			return "Ativo";
		}
		
		return "Inativo";
	}
	
	public String getTipoAcesso() {
		
		return getGrupoAcesso().getTipo();
	}
}
