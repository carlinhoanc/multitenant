package br.com.erp.tenant.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.tenant.dto.GrupoAcessoDTO;
import br.com.erp.tenant.model.GrupoAcessoTenant;

@Repository
public interface  GrupoAcessoTenantRepository extends JpaRepository<GrupoAcessoTenant, Long> {

	Optional<GrupoAcessoTenant> findById(long l);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 GrupoAcessoTenant m "
			+ "WHERE m.ativo IS TRUE "
			+ "		 AND m.id= :id ")
	GrupoAcessoTenant findPeloId(@Param("id") Long id);
	
	@Query(value = "SELECT g FROM GrupoAcessoTenant g WHERE g.ativo IS TRUE")
	List<GrupoAcessoTenant> findAllUGrupoAcessosByAtivoTrue();
	
	@Query(value = "SELECT new br.com.erp.tenant.dto.GrupoAcessoDTO(g.id, g.nome, g.ativo) FROM GrupoAcessoTenant g WHERE g.ativo IS TRUE")
	List<GrupoAcessoDTO> buscaTodosUGrupoAcessosAtivoTrue();
}
