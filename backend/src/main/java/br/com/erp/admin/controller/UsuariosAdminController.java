package br.com.erp.admin.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.erp.admin.dto.UsuarioAdminCriarDTO;
import br.com.erp.admin.dto.UsuarioAdminFilterRequest;
import br.com.erp.admin.dto.UsuarioAdminListDTO;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.service.UsuariosService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuario/admin")
public class UsuariosAdminController {

	@Autowired
	private final UsuariosService usuariosService;

	public UsuariosAdminController(UsuariosService usuariosService) {
		super();
		this.usuariosService = usuariosService;
	}

	@Transactional
	@PostMapping("/criar")
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<String> novoUsuario(@RequestBody UsuarioAdminCriarDTO dto) {

		Usuarios obj = usuariosService.create(dto);
		if (obj == null) {

			return new ResponseEntity<>("JA_EXISTE_UM_USUARIO_CADASTRADO_COM_ESSE_EMAIL", HttpStatus.PAYMENT_REQUIRED);
		}
		URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(obj.getId()).toUri();

		return ResponseEntity.created(uri).build();
	}

	@PostMapping("/listar")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR' , 'SCOPE_COLABORADOR')")
	public ResponseEntity<Page<UsuarioAdminListDTO>> listaUsuarios(@RequestBody UsuarioAdminFilterRequest filtros,JwtAuthenticationToken jwtAuth) {
				
		Page<UsuarioAdminListDTO> usuarios = usuariosService.Lista(filtros, jwtAuth);
		
		return ResponseEntity.ok(usuarios);
	}
	
	@GetMapping("/ver/{id}")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR', 'SCOPE_COLABORADOR')")
	public ResponseEntity<?> verConta(@PathVariable Long id) {
		
		UsuarioAdminListDTO obj = usuariosService.buscaUsuario(id);

		return ResponseEntity.ok(obj);
	}
	
	@PutMapping(value = "/atualizar/{id}")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR', 'SCOPE_COLABORADOR')")
	public ResponseEntity<Usuarios> update(@PathVariable Long id, @Valid @RequestBody UsuarioAdminCriarDTO objDTO, JwtAuthenticationToken jwtAuth) {
		
		Usuarios obj = usuariosService.update(id, objDTO , jwtAuth);
		
		return ResponseEntity.ok(obj);
	}
	
	@PutMapping(value = "/delete/{id}")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR')")
	public ResponseEntity<Usuarios> delete(@PathVariable Long id, @Valid @RequestBody Usuarios objDTO) {
		
		Usuarios obj = usuariosService.delete(id, objDTO);
		
		return ResponseEntity.ok(obj);
	}
}
