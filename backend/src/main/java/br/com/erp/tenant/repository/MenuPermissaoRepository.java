package br.com.erp.tenant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.tenant.dto.MenusContaDTO;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.MenuPermissao;

@Repository
public interface MenuPermissaoRepository extends JpaRepository<MenuPermissao, Long> {

    @Query("	SELECT "
    		+ "		NEW br.com.erp.tenant.dto.MenusContaDTO(m.menuConta)"
    		+ " FROM"
    		+ "		MenuPermissao m"
    		+ " JOIN"
    		+ "		m.permissao p"
    		+ " WHERE"
    		+ "		p.grupoAcesso = :grupo"
    		+ "	ORDER BY"
    		+ "		m.menuConta ASC")
    List<MenusContaDTO> buscaMenus(@Param("grupo") GrupoAcessoTenant grupo);
}