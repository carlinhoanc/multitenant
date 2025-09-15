package br.com.erp.tenant.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import br.com.erp.tenant.dto.UsuarioContaFilterRequest;
import br.com.erp.tenant.dto.UsuarioContaListDTO;
import br.com.erp.tenant.model.UsuarioTenant;
import br.com.erp.tenant.service.PermissaoService;
import br.com.erp.tenant.service.PermissaoService.PermissaoValidacao;
import br.com.erp.tenant.service.UsuariosServiceConta;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuario/conta")
public class UsuariosContaController {

	@Autowired
	private UsuariosServiceConta usuariosServiceConta;
	
	@Autowired
	private PermissaoService permissaoService;
	
	@Transactional
	@PostMapping("/criar")
	public ResponseEntity<String> criar(@RequestBody UsuarioAdminCriarDTO dto) {

		permissaoService.validar("usuarios", PermissaoValidacao::criar);
		
		UsuarioTenant obj = usuariosServiceConta.create(dto);
		if(obj == null) {
			return new ResponseEntity<>("JA_EXISTE_UM_USUARIO_CADASTRADO_COM_ESSE_EMAIL", HttpStatus.PAYMENT_REQUIRED);
		}
		
		URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(obj.getId()).toUri();
		
		return ResponseEntity.created(uri).build();
	}
	
	@Transactional
	@GetMapping("/poder_criar")
	public Boolean podeCriar() {
		
		permissaoService.validar("usuarios", PermissaoValidacao::ver);
		
		return usuariosServiceConta.atigiuLimite();
	}

	@PostMapping("/listar")
	public ResponseEntity<Page<UsuarioContaListDTO>> listaUsuarios(@RequestBody UsuarioContaFilterRequest filtros) {
				
		permissaoService.validar("usuarios", PermissaoValidacao::ver);
		
		Page<UsuarioContaListDTO> usuarios = usuariosServiceConta.Lista(filtros);
		
		return ResponseEntity.ok(usuarios);
	}
	
	@GetMapping("/ver/{id}")
	public ResponseEntity<?> verConta(@PathVariable Long id) {
		
		permissaoService.validar("usuarios", PermissaoValidacao::ver);	
		UsuarioContaListDTO obj = usuariosServiceConta.buscaUsuario(id);

		return ResponseEntity.ok(obj);
	}
	
	@PutMapping(value = "/atualizar/{id}")
	public ResponseEntity<String> update(@PathVariable Long id, @Valid @RequestBody UsuarioAdminCriarDTO objDTO) {
	
		permissaoService.validar("usuarios", PermissaoValidacao::atualizar);
		UsuarioTenant obj = usuariosServiceConta.update(id, objDTO);
		
		URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(obj.getId()).toUri();
		
		return ResponseEntity.created(uri).build();
	}
	
	@PutMapping(value = "/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		
		permissaoService.validar("usuarios", PermissaoValidacao::excluir);		
		UsuarioTenant obj = usuariosServiceConta.delete(id);
		
		URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(obj.getId()).toUri();
		
		return ResponseEntity.created(uri).build();
	}
}
