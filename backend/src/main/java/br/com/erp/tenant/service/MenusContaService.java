package br.com.erp.tenant.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import br.com.erp.security.JwtService;
import br.com.erp.tenant.dto.MenusContaDTO;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.UsuarioTenant;
import br.com.erp.tenant.repository.GrupoAcessoTenantRepository;
import br.com.erp.tenant.repository.MenuPermissaoRepository;
import br.com.erp.tenant.repository.UsuarioTenantRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenusContaService {

	@Autowired
	private UsuarioTenantRepository rUsuarioTenant;
	
	@Autowired
	private MenuPermissaoRepository rMenusConta;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private GrupoAcessoTenantRepository rGrupoAcesso;
	
	public List<MenusContaDTO> menus(String email) {
		
		GrupoAcessoTenant idGrupo = null;
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		var scopo = auth.getAuthorities().toString();
		
    	if(scopo.equals("[SCOPE_INTEGRADOR]") || scopo.equals("[SCOPE_ADMIN]")) {
    		idGrupo = rGrupoAcesso.findPeloId(1L);
    	} else {
    		Optional<UsuarioTenant> user = rUsuarioTenant.findByEmail(jwtService.getUsuario());
    		if(user.isPresent()) {
    			idGrupo = user.get().getGrupoAcesso();
    		}
    	}
		
		List<MenusContaDTO> menusPermissoes= rMenusConta.buscaMenus(idGrupo);
		
		return menusPermissoes;
	}
}
