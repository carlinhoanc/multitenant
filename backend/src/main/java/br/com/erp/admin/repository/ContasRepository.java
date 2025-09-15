package br.com.erp.admin.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.admin.dto.ContaDTO;
import br.com.erp.admin.model.Contas;

@Repository
public interface ContasRepository extends JpaRepository<Contas, Long> , ContasRepositoryCustom {

	Optional<Contas> findByEmail(String email);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Contas m "
			+ "WHERE m.email = :email")
	List<Contas> findContasPeloEmail(@Param("email") String email);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Contas m "
			+ "WHERE m.lixeira IS NOT TRUE")
	List<Contas> findContasNaoExcluidas();
	
	@Query(value = ""
			+ "SELECT "
			+ "		 new br.com.erp.admin.dto.ContaDTO(m) "
			+ "FROM "
			+ "		 Contas m "
			+ "WHERE m.id = :id")
	Optional<ContaDTO> findContaPeloID(@Param("id") Long id);
	
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Contas m "
			+ "WHERE m.schemaName = :schemaName")
	Optional<Contas> buscaContaPeloSchema(@Param("schemaName") String schemaName);
	
	
	
	
}
