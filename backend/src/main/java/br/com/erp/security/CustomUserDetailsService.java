package br.com.erp.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.erp.admin.repository.UsuariosRepository;
import br.com.erp.tenant.repository.UsuarioTenantRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuariosRepository usuarioRepository;
    
    private final UsuarioTenantRepository usuarioTenantRepository;

    public CustomUserDetailsService(UsuariosRepository usuarioRepository, UsuarioTenantRepository usuarioTenantRepository) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioTenantRepository = usuarioTenantRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    	return 
				usuarioRepository.findById(Long.parseLong(username))
    				.map(UserDetailsAdapter::new)
    				.orElseGet(
    						() ->
    							usuarioTenantRepository.findById(Long.parseLong(username))
    							.map(UserDetailsAdapter::new)
    							.orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username))
    						);
    }
}