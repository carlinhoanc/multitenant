package br.com.erp.tenant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.erp.tenant.model.CategoriaTarefa;

@Repository
public interface CategoriaTarefaRepository  extends JpaRepository<CategoriaTarefa, Long> {

	Optional<CategoriaTarefa> findById(long l);

}
