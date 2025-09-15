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

@Entity
@Table(name = "menus_permissao", schema = "admin")
public class MenusPermissao {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menus_permissao_seq")
	@SequenceGenerator(name = "menus_permissao_seq", sequenceName = "menus_permissao_id_seq", allocationSize = 1)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "menus")
	private Menus menus;
	
	@ManyToOne
	@JoinColumn(name = "menus_acesso_id")
	private GrupoAcessos grupoAcesso;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Menus getMenus() {
		return menus;
	}

	public void setMenus(Menus menus) {
		this.menus = menus;
	}

	public GrupoAcessos getGrupoAcesso() {
		return grupoAcesso;
	}

	public void setGrupoAcesso(GrupoAcessos grupoAcesso) {
		this.grupoAcesso = grupoAcesso;
	}

	public MenusPermissao(Long id, Menus menus, GrupoAcessos grupoAcesso) {
		super();
		this.id = id;
		this.menus = menus;
		this.grupoAcesso = grupoAcesso;
	}

	public MenusPermissao(Menus menus) {
		super();
		this.menus = menus;
	}
	
}
