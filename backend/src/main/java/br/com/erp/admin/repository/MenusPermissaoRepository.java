package br.com.erp.admin.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.admin.dto.MenusPermissoesDTO;
import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.MenusPermissao;

@EnableJpaRepositories
@Repository
public interface MenusPermissaoRepository extends JpaRepository<MenusPermissao, Long>{

	@Query(value = ""
			+ "SELECT "
			+ "		 NEW br.com.erp.admin.dto.MenusPermissoesDTO(p.menus) "
			+ "FROM "
			+ "		 MenusPermissao p "
			+ "JOIN "
			+ "		 p.menus m "
			+ "WHERE "
			+ "		 m.status IS TRUE "
			+ "		 AND m.menuPai IS NULL "
			+ "		 AND m.admin IS TRUE"
			+ "		 AND p.grupoAcesso = :grupo")
	List<MenusPermissoesDTO> findMenusAdminByStatusTrueMenuPaiNullAdminTruePeloGrupo(@Param("grupo") GrupoAcessos grupo);

}
