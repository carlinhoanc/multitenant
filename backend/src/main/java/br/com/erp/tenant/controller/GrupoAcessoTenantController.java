package br.com.erp.tenant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.security.JwtService;
import br.com.erp.tenant.dto.GrupoAcessoDTO;
import br.com.erp.tenant.dto.PermissaoTenantDTO;
import br.com.erp.tenant.dto.PermissoesFilterRequest;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.service.GrupoAcessoTenantService;
import br.com.erp.tenant.service.PermissaoService;
import br.com.erp.tenant.service.PermissaoService.PermissaoValidacao;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/grupoacesso")
@RequiredArgsConstructor
public class GrupoAcessoTenantController {
	
	@Autowired
	private GrupoAcessoTenantService service;
    
	@Autowired
    private PermissaoService permissaoService;
	
	@Autowired
	private JwtService jwtService;

    @GetMapping("usuario/listar")
    public List<GrupoAcessoDTO> listar() {
    	
        permissaoService.validar("grupo-acesso", PermissaoValidacao::ver);
        
        return service.listaTodosGrupos();
    }
    
    @PostMapping("usuario/permissoes")
    @PreAuthorize("isAuthenticated()")
    public List<PermissaoTenantDTO> permissoes(@RequestBody PermissoesFilterRequest filtro) {
    	
    	String email = jwtService.getUsuario();
        return service.buscaPermissao(filtro, email);
    }

    @PostMapping
    public GrupoAcessoTenant criar(@RequestBody GrupoAcessoTenant grupo) {
    	
        permissaoService.validar("grupo-acesso", PermissaoValidacao::criar);
        
        return service.criar(grupo);
    }

    @PutMapping("/{id}")
    public GrupoAcessoTenant atualizar(@PathVariable Long id, @RequestBody GrupoAcessoTenant grupo) {
       
    	permissaoService.validar("grupo-acesso", PermissaoValidacao::atualizar);
    	
    	return service.atualizar(id, grupo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        
    	permissaoService.validar("grupo-acesso", PermissaoValidacao::excluir);

    	service.deletar(id);
    }
}
