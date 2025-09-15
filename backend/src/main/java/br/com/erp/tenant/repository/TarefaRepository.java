package br.com.erp.tenant.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.tenant.dto.GrupoQuantidade;
import br.com.erp.tenant.model.Tarefa;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

	Optional<Tarefa> findById(long l);
	
	@Query(value = ""
			+ "SELECT "
			+ "		 m "
			+ "FROM "
			+ "		 Tarefa m "
			+ "WHERE m.id = :id")
	Tarefa buscaPeloID(@Param("id") Long id);
	
	@Query("SELECT new br.com.erp.tenant.dto.GrupoQuantidade(c, COUNT(t)) " +  "FROM Tarefa t JOIN t.categoria c GROUP BY c.nome")
    List<GrupoQuantidade> totalPorCategoria();

    @Query("SELECT new br.com.erp.tenant.dto.GrupoQuantidade(u, COUNT(t)) " + "FROM Tarefa t JOIN t.criador u GROUP BY u.nome")
    List<GrupoQuantidade> totalPorUsuario();

    @Query("SELECT new br.com.erp.tenant.dto.GrupoQuantidade(t, COUNT(t)) " + "FROM Tarefa t GROUP BY t.ativo")
    List<GrupoQuantidade> totalPorStatus();

}
