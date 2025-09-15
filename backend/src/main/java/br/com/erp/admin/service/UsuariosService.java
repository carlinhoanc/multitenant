package br.com.erp.admin.service;

import java.time.Instant;
import java.util.Optional;

import org.hibernate.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import br.com.erp.admin.dto.UsuarioAdminCriarDTO;
import br.com.erp.admin.dto.UsuarioAdminFilterRequest;
import br.com.erp.admin.dto.UsuarioAdminListDTO;
import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.GrupoAcessoRepository;
import br.com.erp.admin.repository.UsuariosRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class UsuariosService {

	@Autowired
	private UsuariosRepository rUsuarios;
	
	@Autowired
	private GrupoAcessoRepository rGrupoAcesso;
	
	private BCryptPasswordEncoder passwordEncode;

	public UsuariosService(UsuariosRepository rUsuarios, GrupoAcessoRepository rGrupoAcesso, BCryptPasswordEncoder passwordEncode) {
		super();
		this.rUsuarios = rUsuarios;
		this.rGrupoAcesso = rGrupoAcesso;
		this.passwordEncode = passwordEncode;
	}

	
	public Page<UsuarioAdminListDTO> Lista(UsuarioAdminFilterRequest filtros, JwtAuthenticationToken jwtAuth) {
		
		Pageable pageable = PageRequest.of(filtros.page(), filtros.size());

		return rUsuarios.findByFilters(filtros,pageable);
		
	}
	
	@Transactional
	public Usuarios create(@Valid UsuarioAdminCriarDTO objDTO) {
		
		var usuario = new Usuarios();
		var user = rUsuarios.findByEmail(objDTO.email().toString());
		if(!user.isEmpty()) {
			return null;
		}
	
		GrupoAcessos grupoAcesso = rGrupoAcesso.findPeloId(objDTO.grupoAcesso());
		if(grupoAcesso == null) {
			grupoAcesso = rGrupoAcesso.findByTipo(GrupoAcessos.Values.USUARIOS.name());
		}
		
		if(objDTO.administrador() == null) {
			usuario.setAdministrador(false);
		} else {
			usuario.setAdministrador(objDTO.administrador());
		}
		
		usuario.setSenha(passwordEncode.encode(objDTO.senha()));
		usuario.setGrupoAcesso(grupoAcesso);
		usuario.setDataCancelamento(null);
		usuario.setDataAtivacao(objDTO.dataAtivacao());
		usuario.setNome(objDTO.nome());
		usuario.setEmail(objDTO.email());
		usuario.setStatus(objDTO.status());
		usuario.setNomeSocial(objDTO.nomeSocial());
		usuario.setSobrenome(objDTO.sobrenome());
		
		return save(usuario);
	}

	@Transactional
	public Usuarios update(Long id, @Valid UsuarioAdminCriarDTO objDTO, JwtAuthenticationToken jwtAuth) {
		
		var usuario = new Usuarios();
		
		if(objDTO.id() != null) {
			usuario.setId(objDTO.id());
		}
		
		if(objDTO.senha() == null || objDTO.senha().isEmpty()) {
			if(objDTO.id() != null) {
				Usuarios user = rUsuarios.buscaUsuarioPeloID(objDTO.id());
				usuario.setSenha(user.getSenha());
			}
		} else {
			usuario.setSenha(passwordEncode.encode(objDTO.senha()));
		}
		
		if(objDTO.status().equals(true)) {
			usuario.setDataCancelamento(null);
		} else {
			usuario.setDataCancelamento(Instant.now());
		}
		
		GrupoAcessos grupoAcesso = rGrupoAcesso.findPeloId(objDTO.grupoAcesso());
		if(grupoAcesso == null) {
			grupoAcesso = rGrupoAcesso.findByTipo(GrupoAcessos.Values.USUARIOS.name()); 
		}
		usuario.setGrupoAcesso(grupoAcesso);
		
		usuario.setDataAtivacao(objDTO.dataAtivacao());
		usuario.setNome(objDTO.nome());
		usuario.setEmail(objDTO.email());
		usuario.setStatus(objDTO.status());
		usuario.setNomeSocial(objDTO.nomeSocial());
		usuario.setSobrenome(objDTO.sobrenome());
		usuario.setAdministrador(objDTO.administrador());
		
		return save(usuario);
	}
	
	@Transactional
	public Usuarios save(Usuarios u) {
		
		return rUsuarios.save(u);
	}
	
	@Transactional
	public Usuarios reativarUsuario(String email) {
		
		Usuarios usuario = buscaUsuarioPeloEmail(email);
		usuario.setStatus(true);
		
		return save(usuario);
	}
	
	public Usuarios buscaUsuarioPeloEmail(String email) {
		
		return rUsuarios.busaUsuarioPeloEmail(email);
	}

	public UsuarioAdminListDTO buscaUsuario(@Valid Long id) {
			
		Optional<UsuarioAdminListDTO> user = rUsuarios.buscaPeloId(id);

		return user.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! ID: " + id, user));
	}
	
	@Transactional
	public Usuarios delete(Long id, @Valid Usuarios usuario) {
		
		usuario.setId(id);
		Usuarios oldUser = rUsuarios.buscaUsuarioPeloID(id);
		oldUser.setStatus(false);
		oldUser.setDataCancelamento(Instant.now());
		
		return save(oldUser);
	}

}
