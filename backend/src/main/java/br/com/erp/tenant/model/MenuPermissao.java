package br.com.erp.tenant.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "menu_permissao")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MenuPermissao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "menus_id")
    private MenusConta menuConta;
    
    @ManyToOne
    @JoinColumn(name = "permissao_id")
    private PermissaoTenant permissao;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MenusConta getMenuConta() {
		return menuConta;
	}

	public void setMenuConta(MenusConta menuConta) {
		this.menuConta = menuConta;
	}

	public PermissaoTenant getPermissao() {
		return permissao;
	}

	public void setPermissao(PermissaoTenant permissao) {
		this.permissao = permissao;
	}
    
}
