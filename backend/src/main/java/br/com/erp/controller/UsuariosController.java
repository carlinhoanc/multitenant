package br.com.erp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.ContaUsuarioRepository;
import br.com.erp.admin.repository.UsuariosRepository;
import br.com.erp.context.TenantContext;

@RestController
@RequestMapping("/usuario")
public class UsuariosController {

	private final UsuariosRepository rUsuarios;
	
	private final ContaUsuarioRepository contaUsuarioRepository;

	public UsuariosController(UsuariosRepository rUsuarios, ContaUsuarioRepository contaUsuarioRepository) {
		super();
		this.rUsuarios = rUsuarios;
		this.contaUsuarioRepository = contaUsuarioRepository;
	}

	@GetMapping("")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<Optional<Usuarios>> usuario(JwtAuthenticationToken jwtAuth) {

		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		TenantContext.setTenantId("admin");
		Optional<Usuarios> usuarios = rUsuarios.findById(id);

		TenantContext.clear();
		return ResponseEntity.ok(usuarios);
	}
	

	@GetMapping("contas")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<?> contasUsuario(JwtAuthenticationToken jwtAuth) {

		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());

		Usuarios user = rUsuarios.buscaUsuarioPeloID(id);

		List<?> schemas = contaUsuarioRepository.buscaContasPorUsuario(user);

		return ResponseEntity.ok(schemas);
	}

}
