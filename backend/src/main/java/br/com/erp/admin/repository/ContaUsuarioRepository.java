package br.com.erp.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.admin.dto.ContasUsuarioLogin;
import br.com.erp.admin.model.ContaUsuario;
import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.Usuarios;
import jakarta.transaction.Transactional;

@Repository
public interface ContaUsuarioRepository extends JpaRepository<ContaUsuario, Long>{

	@Query(""
			+ "SELECT DISTINCT"
			+ "		new br.com.erp.admin.dto.ContasUsuarioLogin(c.conta.schemaName, c.conta.nome) "
			+ "FROM "
			+ "		ContaUsuario c "
			+ "WHERE "
			+ "		(:user IS NULL OR c.usuario = :user)"
			+ "		AND status IS TRUE")
	List<ContasUsuarioLogin> buscaContasPorUsuario(@Param("user") Usuarios user);
	
	@Modifying
    @Transactional
    @Query("DELETE FROM ContaUsuario c WHERE c.conta = :conta")
    void deleleTodosPelaConta(@Param("conta") Contas conta);
	
	@Modifying
    @Transactional
    @Query("DELETE FROM ContaUsuario c WHERE c.conta = :conta AND c.usuario = :usuario")
    void deletaPelaContaUsuario(@Param("conta") Contas conta,@Param("usuario") Usuarios usuario);
	

	@Modifying
    @Transactional
    @Query("UPDATE ContaUsuario c SET status=:status WHERE c.conta = :conta AND c.usuario = :usuario")
    void updatePelaContaUsuario(@Param("status") Boolean status, @Param("conta") Contas conta,@Param("usuario") Usuarios usuario);
}
