package br.com.erp.admin.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import br.com.erp.admin.model.Menus;

@EnableJpaRepositories
@Repository
public interface MenusRepository extends JpaRepository<Menus, Long>{

	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Menus m "
			+ "WHERE m.status IS TRUE "
			+ "		 AND menuPai IS NULL "
			+ "		 AND admin IS TRUE")
	List<Menus> findMenusAdminByStatusTrueMenuPaiNullAdminTrue();
	
}
