package br.com.erp.admin.dto;

import com.nimbusds.jose.shaded.gson.JsonArray;
import com.nimbusds.jose.shaded.gson.JsonObject;

import br.com.erp.admin.model.Menus;

public class MenusPermissoesDTO {

	private Long id;
	private String nome;
	private String route;
	private String name;
	private String type;
	private String icon;
	private Menus menuPai;
	private Boolean admin;
	private Boolean status;
	private String permissoes;

	public MenusPermissoesDTO(Menus menu) {
		super();
		this.id = menu.getId();
		this.nome = menu.getIcon();
		this.route = menu.getRoute();
		this.name = menu.getName();
		this.type = menu.getType();
		this.icon = menu.getIcon();
		this.menuPai = menu.getMenuPai();
		this.admin = menu.getAdmin();
		this.status = menu.getStatus();
		this.permissoes = menu.getPermissions();
	}

	public MenusPermissoesDTO(Long id, String nome, String route, String name, String type, String icon, Menus menuPai,
			Boolean admin, Boolean status, String permissoes) {
		super();
		this.id = id;
		this.nome = nome;
		this.route = route;
		this.name = name;
		this.type = type;
		this.icon = icon;
		this.menuPai = menuPai;
		this.admin = admin;
		this.status = status;
		this.permissoes = permissoes;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public void setMenuPai(Menus menuPai) {
		this.menuPai = menuPai;
	}

	public void setAdmin(Boolean admin) {
		this.admin = admin;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public void setPermissoes(String permissoes) {
		this.permissoes = permissoes;
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public String getRoute() {
		return route;
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}

	public String getIcon() {
		return icon;
	}

	public Menus getMenuPai() {
		return menuPai;
	}

	public Boolean getAdmin() {
		return admin;
	}

	public Boolean getStatus() {
		return status;
	}

	public String getPermissoes() {
		return permissoes;
	}

	public String getPermissions() {

		JsonArray ja = new JsonArray();
		String[] permissoes = getPermissoes().split(",");
	    for (String s : permissoes) {
		    ja.add(s);
	    }

		JsonObject permissions = new JsonObject();
		permissions.add("only", ja);
		
		JsonArray perm= new JsonArray();
		
		perm.add(permissions);
		
		return perm.toString();

	}
}
