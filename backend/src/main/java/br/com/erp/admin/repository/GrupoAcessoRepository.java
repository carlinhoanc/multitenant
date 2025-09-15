package br.com.erp.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.admin.model.GrupoAcessos;

@Repository
public interface GrupoAcessoRepository extends JpaRepository<GrupoAcessos, Long>{

	GrupoAcessos findByTipo(String tipo);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 GrupoAcessos m "
			+ "WHERE m.status IS TRUE "
			+ "		 AND m.id= :id ")
	GrupoAcessos findPeloId(@Param("id") Long id);
	
	@Query(value = "SELECT g FROM GrupoAcessos g WHERE g.status IS TRUE")
	List<GrupoAcessos> findAllUGrupoAcessosByStatusTrue();

}
