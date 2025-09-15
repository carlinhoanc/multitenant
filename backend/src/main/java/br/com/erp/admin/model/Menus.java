package br.com.erp.admin.model;

import com.nimbusds.jose.shaded.gson.JsonArray;
import com.nimbusds.jose.shaded.gson.JsonObject;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "menus", schema = "admin")
public class Menus {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menus_seq")
	@SequenceGenerator(name = "menus_seq", sequenceName = "menus_id_seq", allocationSize = 1)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;

	private String nome;

	private String route;

	private String name;

	private String type;

	private String icon;

	@OneToOne
	@JoinColumn(name = "menu_pai")
	private Menus menuPai;

	private Boolean admin;

	private Boolean status;

	private String permissoes;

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

	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public Menus getMenuPai() {
		return menuPai;
	}

	public void setMenuPai(Menus menuPai) {
		this.menuPai = menuPai;
	}

	public Boolean getAdmin() {
		return admin;
	}

	public void setAdmin(Boolean admin) {
		this.admin = admin;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getPermissoes() {
		return permissoes;
	}

	public void setPermissoes(String permissoes) {
		this.permissoes = permissoes;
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
