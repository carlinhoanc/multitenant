package br.com.erp.tenant.service;

import java.util.Optional;
import java.util.function.Predicate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.erp.security.JwtService;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.PermissaoTenant;
import br.com.erp.tenant.model.UsuarioTenant;
import br.com.erp.tenant.repository.GrupoAcessoTenantRepository;
import br.com.erp.tenant.repository.UsuarioTenantRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissaoService {

	@Autowired
    private GrupoAcessoTenantRepository grupoRepository;

	@Autowired
	private UsuarioTenantRepository rUsuarioTenant;
	
	@Autowired
	private JwtService jwtService;

    public void validar(String componente, Predicate<PermissaoValidacao> condicao) {
        
    	// Suponha que o grupo do usuário esteja em contexto
    	Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    	
    	var scopo = auth.getAuthorities().toString();
    	
    	GrupoAcessoTenant grupo = getGrupoDoUsuario(Boolean.FALSE);
    	if(scopo.equals("[SCOPE_INTEGRADOR]") || scopo.equals("[SCOPE_ADMIN]")) {
    		grupo = getGrupoDoUsuario(Boolean.TRUE);
    	}

        grupo.getPermissoes().stream()
            .filter(p -> p.getComponente().equalsIgnoreCase(componente))
            .findFirst()
            .filter(cond -> condicao.test(new PermissaoValidacao(cond)))
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "SEM_PERMISSAO_PARA_" + componente.toUpperCase()));
    }
    
    public boolean podeAcessar(String componente, Predicate<PermissaoValidacao> condicao) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        var scopo = auth.getAuthorities().toString();

        GrupoAcessoTenant grupo = getGrupoDoUsuario(Boolean.FALSE);
        if (scopo.equals("[SCOPE_INTEGRADOR]") || scopo.equals("[SCOPE_ADMIN]")) {
            grupo = getGrupoDoUsuario(Boolean.TRUE);
        }

        return grupo.getPermissoes().stream()
                .filter(p -> p.getComponente().equalsIgnoreCase(componente))
                .findFirst()
                .map(p -> condicao.test(new PermissaoValidacao(p)))
                .orElse(false);
    }
    
    public record PermissaoValidacao(PermissaoTenant permissao) {
    	
        public boolean criar() { return permissao.isCriar(); }
        public boolean atualizar() { return permissao.isAtualizar(); }
        public boolean ver() { return permissao.isVer(); }
        public boolean excluir() { return permissao.isExcluir(); }
    }

    private GrupoAcessoTenant getGrupoDoUsuario(Boolean ehUser) {
    	
    	Optional<UsuarioTenant> user = rUsuarioTenant.findByEmail(jwtService.getUsuario());
    	
    	if(ehUser.equals(Boolean.TRUE)) {
    		return grupoRepository.findById(1).orElseThrow();	
    	}
    	if(user.isPresent()) {
    		GrupoAcessoTenant ga =	grupoRepository.findById(user.get().getGrupoAcesso().getId()).orElseThrow();
    		return ga;
    	}
    	// ⚠️ Substituir com extração real do grupo (via JWT/contexto)
        return grupoRepository.findById(1L).orElseThrow();
    }
}