package br.com.erp.admin.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.admin.dto.UsuarioAdminListDTO;
import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.Usuarios;
import jakarta.validation.Valid;

@Repository
public interface UsuariosRepository extends JpaRepository<Usuarios, Long> , UsuariosRepositoryCustom{
 
	Optional<Usuarios> findByEmail(String email);

	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Usuarios m "
			+ "WHERE m.email = :email")
	Usuarios busaUsuarioPeloEmail(@Param("email") String email);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Usuarios m "
			+ "WHERE m.email = :email AND m.status IS TRUE")
	Optional<Usuarios> findByEmailStatusTrue(String email);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Usuarios m "
			+ "WHERE m.id = :id")
	Usuarios buscaUsuarioPeloID(@Param("id") Long id);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 new br.com.erp.admin.dto.UsuarioAdminListDTO(u.id, u.nome, u.sobrenome, u.nomeSocial, u.email, u.administrador, u.status, u.grupoAcesso, u.dataAtivacao, u.dataCancelamento) "
			+ "FROM "
			+ "		 Usuarios u "
			+ "WHERE u.id = :id")
	Optional<UsuarioAdminListDTO> buscaPeloId(@Valid Long id);
	
	List<Usuarios> findByGrupoAcesso(GrupoAcessos grupoAcesso);
	
	List<Usuarios> findByStatus(Boolean status);
	
	Optional<Usuarios> findByAdministradorIsTrue();

}
