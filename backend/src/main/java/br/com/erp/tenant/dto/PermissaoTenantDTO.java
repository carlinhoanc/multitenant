package br.com.erp.tenant.dto;

import br.com.erp.tenant.model.PermissaoTenant;

public class PermissaoTenantDTO {

	  private Long id;

	  private String componente;

	  private boolean criar;

	  private boolean atualizar;

	  private boolean ver;

	  private boolean excluir;
	  
	  public PermissaoTenantDTO(Long id, String componente, boolean criar, boolean atualizar, boolean ver,
			boolean excluir) {
		super();
		this.id = id;
		this.componente = componente;
		this.criar = criar;
		this.atualizar = atualizar;
		this.ver = ver;
		this.excluir = excluir;
	}

	  public PermissaoTenantDTO(PermissaoTenant permissao) {
			super();
			this.id = permissao.getId();
			this.componente = permissao.getComponente();
			this.criar = permissao.isCriar();
			this.atualizar = permissao.isAtualizar();
			this.ver = permissao.isVer();
			this.excluir = permissao.isExcluir();
	  }
	  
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

}
