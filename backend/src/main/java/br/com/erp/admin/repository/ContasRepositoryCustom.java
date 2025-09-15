package br.com.erp.admin.repository;

import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.Usuarios;

public interface ContasRepositoryCustom {

	Page<Contas> findByFilters(
			String nome,
			Boolean status,
			LocalDate dataInicio, 
			LocalDate dataFim,
			Boolean ehAdmin,
			Usuarios user,
			Pageable pageable);
}
