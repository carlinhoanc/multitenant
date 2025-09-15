package br.com.erp.admin.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.erp.admin.dto.UsuarioAdminFilterRequest;
import br.com.erp.admin.dto.UsuarioAdminListDTO;

public interface UsuariosRepositoryCustom {

	Page<UsuarioAdminListDTO> findByFilters(UsuarioAdminFilterRequest filtros, Pageable pageable);
}
