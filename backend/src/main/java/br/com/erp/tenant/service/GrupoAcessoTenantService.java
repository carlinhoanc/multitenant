package br.com.erp.tenant.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import br.com.erp.security.JwtService;
import br.com.erp.tenant.dto.GrupoAcessoDTO;
import br.com.erp.tenant.dto.PermissaoTenantDTO;
import br.com.erp.tenant.dto.PermissoesFilterRequest;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.PermissaoTenant;
import br.com.erp.tenant.model.UsuarioTenant;
import br.com.erp.tenant.repository.GrupoAcessoTenantRepository;
import br.com.erp.tenant.repository.PermissaoTenantRepository;
import br.com.erp.tenant.repository.UsuarioTenantRepository;
import br.com.erp.util.tenant.UsuarioUtil;

@Service
public class GrupoAcessoTenantService {
	
	@Autowired
    private GrupoAcessoTenantRepository grupoRepository;
	
	@Autowired
	private PermissaoTenantRepository rPermissaoTenant;
	
	@Autowired
	private GrupoAcessoTenantRepository rGrupoAcesso;

	@Autowired
	private UsuarioTenantRepository rUsuarioTenant;

	@Autowired
	private JwtService jwtService;
	
	
	public GrupoAcessoTenantService(GrupoAcessoTenantRepository grupoRepository,
			PermissaoTenantRepository rPermissaoTenant, GrupoAcessoTenantRepository rGrupoAcesso,
			UsuarioTenantRepository rUsuarioTenant, JwtService jwtService) {
		super();
		this.grupoRepository = grupoRepository;
		this.rPermissaoTenant = rPermissaoTenant;
		this.rGrupoAcesso = rGrupoAcesso;
		this.rUsuarioTenant = rUsuarioTenant;
		this.jwtService = jwtService;
	}

	public List<GrupoAcessoDTO> listaTodosGrupos () {
		
        return grupoRepository.buscaTodosUGrupoAcessosAtivoTrue();	
	}
	
	public List<PermissaoTenantDTO> listaPermissoes() {
		
		@SuppressWarnings("unused")
		GrupoAcessoTenant grupo = null;
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		var scopo = auth.getAuthorities().toString();
		
    	if(scopo.equals("[SCOPE_INTEGRADOR]") || scopo.equals("[SCOPE_ADMIN]")) {
    		grupo = rGrupoAcesso.findPeloId(1L);
    	} else {
    		Optional<UsuarioTenant> user = rUsuarioTenant.findByEmail(jwtService.getUsuario());
    		if(user.isPresent()) {
    			grupo = user.get().getGrupoAcesso();
    		}
    	}
		
		return rPermissaoTenant.buscaTodosAcessosDoUsuario(grupo);
	}
	
	public List<PermissaoTenantDTO> buscaPermissao (PermissoesFilterRequest filtro, String email) {
		
		@SuppressWarnings("unused")
		GrupoAcessoTenant grupo = null;
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		var scopo = auth.getAuthorities().toString();
		
    	if(scopo.equals("[SCOPE_INTEGRADOR]") || scopo.equals("[SCOPE_ADMIN]")) {
    		grupo = rGrupoAcesso.findPeloId(1L);
    	} else {
    		Optional<UsuarioTenant> user = rUsuarioTenant.findByEmail(email);
    		if(user.isPresent()) {
    			grupo = user.get().getGrupoAcesso();
    		} else {
    			grupo = rGrupoAcesso.findPeloId(1L);
    		}
    	}    		
		
		List<PermissaoTenant> page = rPermissaoTenant.findAll(
		        UsuarioUtil.filtrarPermissao(
		            filtro.componente(),
		            filtro.criar(),
		            filtro.atualizar(),
		            filtro.ver(),
		            filtro.excluir(),
		            grupo
		        )
		    );
		List<PermissaoTenantDTO> lista = page.stream().map(PermissaoTenantDTO::new).toList();
		
		return lista;
	}
	
	
	public GrupoAcessoTenant criar (GrupoAcessoTenant grupo) {
		
		return grupoRepository.save(grupo);
	}
	
	public GrupoAcessoTenant atualizar(Long id, GrupoAcessoTenant grupo) {
	    
        grupo.setId(id);
        
        return grupoRepository.save(grupo);
    }
	
	public void deletar(Long id) {
        
		grupoRepository.deleteById(id);
    }
	
}
