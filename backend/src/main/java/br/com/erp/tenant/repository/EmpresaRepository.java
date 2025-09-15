package br.com.erp.tenant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.tenant.model.Empresa;

@Repository
public interface EmpresaRepository  extends JpaRepository<Empresa, Long> {

	Optional<Empresa> findById(long l);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Empresa m "
			+ "WHERE m.id = :id")
	Empresa buscaPeloID(@Param("id") Long id);

}
