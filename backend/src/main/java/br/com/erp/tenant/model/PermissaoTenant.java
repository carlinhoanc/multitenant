package br.com.erp.tenant.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permissao")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PermissaoTenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String componente;

    private boolean criar;

    private boolean atualizar;

    private boolean ver;

    private boolean excluir;

    @ManyToOne
    @JoinColumn(name = "grupo_acesso_id")
    private GrupoAcessoTenant grupoAcesso;
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getComponente() {
		return componente;
	}

	public void setComponente(String componente) {
		this.componente = componente;
	}

	public boolean isCriar() {
		return criar;
	}

	public void setCriar(boolean criar) {
		this.criar = criar;
	}

	public boolean isAtualizar() {
		return atualizar;
	}

	public void setAtualizar(boolean atualizar) {
		this.atualizar = atualizar;
	}

	public boolean isVer() {
		return ver;
	}

	public void setVer(boolean ver) {
		this.ver = ver;
	}

	public boolean isExcluir() {
		return excluir;
	}

	public void setExcluir(boolean excluir) {
		this.excluir = excluir;
	}

	public GrupoAcessoTenant getGrupoAcesso() {
		return grupoAcesso;
	}

	public void setGrupoAcesso(GrupoAcessoTenant grupoAcesso) {
		this.grupoAcesso = grupoAcesso;
	}
    
}
