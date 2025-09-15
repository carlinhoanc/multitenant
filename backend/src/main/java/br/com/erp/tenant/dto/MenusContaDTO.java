package br.com.erp.tenant.dto;

import br.com.erp.tenant.model.MenusConta;

public class MenusContaDTO {

    private Long id;
    private String name;
    private String route;
    private String icon;
    private String type;
    private Boolean admin;
    private Long menuPai;
    private String nome;

    // Construtor que recebe MenusConta
    public MenusContaDTO(MenusConta menus) {
        this.id = menus.getId();
        this.name = menus.getName();
        this.route = menus.getRoute();
        this.icon = menus.getIcon();
        this.type = menus.getType();
        this.admin = menus.getAdmin();
        this.menuPai = menus.getMenuPai();
        this.nome = menus.getNome();
    }

    // Getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Boolean getAdmin() { return admin; }
    public void setAdmin(Boolean admin) { this.admin = admin; }

    public Long getMenuPai() { return menuPai; }
    public void setMenuPai(Long menuPai) { this.menuPai = menuPai; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
