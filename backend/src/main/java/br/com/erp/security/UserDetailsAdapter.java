package br.com.erp.security;

import java.util.Collection;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import br.com.erp.admin.model.Usuarios;
import br.com.erp.tenant.model.UsuarioTenant;

public class UserDetailsAdapter implements UserDetails {

	private static final long serialVersionUID = 3744902412079576958L;

	private final String username;
    
	private final String password;
    
	private final Collection<? extends GrantedAuthority> authorities;
    
	private final boolean enabled;

    // Construtor para admin
    public UserDetailsAdapter(Usuarios usuario) {
        this.username = usuario.getEmail();
        this.password = usuario.getSenha();
        this.enabled = usuario.getStatus();
        this.authorities = Set.of(new SimpleGrantedAuthority(usuario.getGrupoAcesso().getTipo()));
    }

    // Construtor para tenant
    public UserDetailsAdapter(UsuarioTenant usuario) {
        this.username = usuario.getEmail();
		this.password = "";
        this.enabled = usuario.getAtivo();
        this.authorities = Set.of(new SimpleGrantedAuthority(usuario.getGrupoAcesso().getId().toString()));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
