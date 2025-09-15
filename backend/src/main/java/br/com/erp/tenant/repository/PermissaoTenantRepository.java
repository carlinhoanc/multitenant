package br.com.erp.tenant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import br.com.erp.tenant.dto.PermissaoTenantDTO;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.PermissaoTenant;

public interface PermissaoTenantRepository extends JpaRepository<PermissaoTenant, Long>, JpaSpecificationExecutor<PermissaoTenant> {

    @Query("SELECT new br.com.erp.tenant.dto.PermissaoTenantDTO(p) FROM PermissaoTenant p WHERE grupoAcesso = :grupoAcesso ")
    List<PermissaoTenantDTO> buscaTodosAcessosDoUsuario(GrupoAcessoTenant grupoAcesso);

}
