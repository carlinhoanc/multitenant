package br.com.erp.admin.dto;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import br.com.erp.admin.model.GrupoAcessos;

public class UsuarioListDTO {

	private Long id;
	private String nome;
	private String sobrenome;
	private String nomeSocial;
	private String email;
	private String ehAdministrador;
	private String ativo; 
	private String tipoAcesso;
	private String dataAtivacao;
	private String dataCancelamento;
		
	public UsuarioListDTO(Long id, String nome, String sobrenome, String nomeSocial, String email,
			Boolean administrador, Boolean status, GrupoAcessos grupoacesso, Instant dataAtivacao, Instant dataCancelamento) {
		super();
		setEhAdministrador(administrador);
		setAtivo(status);
		setDataAtivacao(dataAtivacao);
		setDataCancelamento(dataCancelamento);
		
		this.id = id;
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.nomeSocial = nomeSocial;
		this.email = email;
		this.ehAdministrador = getEhAdministrador();
		this.ativo = getAtivo();
		this.tipoAcesso = grupoacesso.getTipo();
		this.dataAtivacao = getDataAtivacao();
		this.dataCancelamento = getDataCancelamento();
	}

	public String getEhAdministrador() {
		return ehAdministrador;
	}

	public void setEhAdministrador(Boolean admin) {
		if(admin) {
			this.ehAdministrador = "Administrador";	
		} else {
			this.ehAdministrador = "Usuario";	
		}
		
	}

	public String getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		if(ativo = Boolean.TRUE) {
			this.ativo = "Ativo";	
		} else {
			this.ativo = "Inativo";	
		}
		
	}

	public String getTipoAcesso() {
		return tipoAcesso;
	}

	public void setTipoAcesso(String tipoAcesso) {
		this.tipoAcesso = tipoAcesso;
	}

	public String getDataAtivacao() {
		return dataAtivacao;
	}

	public void setDataAtivacao(Instant dataAtivacao) {
		if(dataAtivacao == null) {
			this.dataAtivacao = "";
		} else {
			this.dataAtivacao = instantTimeFormat(dataAtivacao.toString());	
		}
	}

	public String getDataCancelamento() {
		return dataCancelamento;
	}

	public void setDataCancelamento(Instant dataCancelamento) {
		if(dataCancelamento == null) {
			this.dataCancelamento = "";
		} else {
			this.dataCancelamento = instantTimeFormat(dataCancelamento.toString());	
		}
		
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
	
	public String instantTimeFormat(String data) {
		
		if(data.isEmpty()) {
			return "";
		}

		String PATTERN_FORMAT = "dd-MM-yyyy";
		
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(PATTERN_FORMAT)
            .withZone(ZoneId.systemDefault());

        Instant newInstant = Instant.parse(data);
        
        String formattedInstant = formatter.format(newInstant);
        
        return formattedInstant;
    }

}
