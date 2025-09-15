package br.com.erp.tenant.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.erp.tenant.dto.UsuarioContaListDTO;
import br.com.erp.tenant.model.UsuarioTenant;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;


@Repository
public interface UsuarioTenantRepository  extends JpaRepository<UsuarioTenant, Long>, JpaSpecificationExecutor<UsuarioTenant> {

	Optional<UsuarioTenant> findByEmail(String email);

	@SuppressWarnings("null")
	@Override
    Page<UsuarioTenant> findAll(@Nullable Specification<UsuarioTenant> spec, Pageable pageable);
	
	@Query(value = ""
			+ "SELECT "  										
			+ "		 new br.com.erp.tenant.dto.UsuarioContaListDTO(u) "
			+ "FROM "
			+ "		 UsuarioTenant u "
			+ "WHERE u.id = :id")
	Optional<UsuarioContaListDTO> buscaPeloId(@Valid Long id);
	
	@Query("SELECT count(u) FROM UsuarioTenant u WHERE u.ativo IS TRUE")
	Long totalAtivos();
}
