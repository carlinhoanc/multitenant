package br.com.erp.admin.controller;

import java.net.URI;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.erp.admin.dto.ContaDTO;
import br.com.erp.admin.dto.ContasFilterRequest;
import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.UsuariosRepository;
import br.com.erp.admin.service.ContasService;
import br.com.erp.admin.service.TenantService;
import br.com.erp.context.TenantContext;
import br.com.erp.security.JwtService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/contas")
@PreAuthorize("isAuthenticated()")
public class ContasController {
	
	@Autowired
	private ContasService contasService;
	
	@Autowired
	private UsuariosRepository rUsuarios;
	
	private final JwtService jwtService;

	@Autowired
	private TenantService tenantService;
	
	public ContasController(JwtService jwtService) {
        this.jwtService = jwtService;
    }
	
	@PostMapping("/listar")
	public ResponseEntity<?> listarContas(@RequestBody ContasFilterRequest filtros, JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Usuarios usuarios = rUsuarios.buscaUsuarioPeloID(id);
		
		if(usuarios != null && 
				(usuarios.getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name()) || 
				usuarios.getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.INTEGRADOR.name()))) {
			
			Page<Contas> contas = contasService.Lista(filtros, usuarios, jwtAuth);
			
			return ResponseEntity.ok(contas);
		}
		
		return new ResponseEntity<>("SEM_PERMISSAO_DE_ACESSO", HttpStatus.PAYMENT_REQUIRED);
	}

	@PostMapping("/criar")
	public ResponseEntity<?> criarConta(@Valid @RequestBody Contas objDTO, JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Optional<Usuarios> usuarios = rUsuarios.findById(id);
		
		if(!usuarios.isEmpty() && 
				(usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name()) || 
				usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.INTEGRADOR.name()))) {
			
			Contas obj = contasService.create(objDTO, jwtAuth);
			
			if(obj == null) {
				
				return new ResponseEntity<>("JA_EXISTE_UMA_CONTA_CADASTRADA_COM_ESSE_EMAIL", HttpStatus.PAYMENT_REQUIRED);
			}
			
			URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(obj.getId()).toUri();
			
			return ResponseEntity.created(uri).build();
		}
			
		return new ResponseEntity<>("SEM_PERMISSAO_DE_ACESSO", HttpStatus.PAYMENT_REQUIRED);
	}

	@GetMapping("/ver/{contaId}")
	public ResponseEntity<?> verConta(@PathVariable Long contaId, JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Optional<Usuarios> usuarios = rUsuarios.findById(id);
		
		if(!usuarios.isEmpty() && 
				(usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name()) || 
						usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.COLABORADOR.name()) || 
				usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.INTEGRADOR.name()))) {
			
			ContaDTO obj = contasService.buscaConta(contaId);
			
			return ResponseEntity.ok(obj);
		}

		return new ResponseEntity<>("SEM_PERMISSAO_DE_ACESSO", HttpStatus.PAYMENT_REQUIRED);
	}
	
	@PutMapping(value = "atualizar/{contaId}")
	public ResponseEntity<?> update(@PathVariable Long contaId, @Valid @RequestBody Contas objDTO, JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Optional<Usuarios> usuarios = rUsuarios.findById(id);
		
		if(!usuarios.isEmpty() && 
				(usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name()) || 
				usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.INTEGRADOR.name()))) {
			
			Contas obj = contasService.update(contaId, objDTO , jwtAuth);
			
			return ResponseEntity.ok(obj);
		}
			
		return new ResponseEntity<>("SEM_PERMISSAO_DE_ACESSO", HttpStatus.PAYMENT_REQUIRED);
	}
	
	@PutMapping(value = "delete/{contaId}")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR')")
	public ResponseEntity<?> delete(@PathVariable Long contaId, @Valid @RequestBody Contas objDTO, JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Optional<Usuarios> usuarios = rUsuarios.findById(id);
		
		if(!usuarios.isEmpty() && 
				(usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name()) || 
				usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.INTEGRADOR.name()))) {
			
			String retorno = contasService.delete(contaId, objDTO);

			return new ResponseEntity<>(retorno, HttpStatus.OK);
		}
		
		return new ResponseEntity<>("SEM_PERMISSAO_DE_ACESSO", HttpStatus.PAYMENT_REQUIRED);
	}
	

	@PutMapping(value = "desativar/{contaId}")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR')")
	public ResponseEntity<?> desativar(@PathVariable Long contaId, @Valid @RequestBody Contas objDTO, JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Optional<Usuarios> usuarios = rUsuarios.findById(id);
		if(!usuarios.isEmpty() && 
				(usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name()) || 
				usuarios.get().getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.INTEGRADOR.name()))) {
			
			Contas obj = contasService.desativar(contaId, objDTO);

			return ResponseEntity.ok(obj);
		}
		
		return new ResponseEntity<>("SEM_PERMISSAO_DE_ACESSO", HttpStatus.PAYMENT_REQUIRED);
	}
	
	@PostMapping("/select-schema")
    public ResponseEntity<?> selecionarSchema(@RequestHeader("Authorization") String token, @RequestParam String schema) {

		if (token == null || !token.startsWith("Bearer ")) {
            return ResponseEntity.status(403).body("Token ausente ou inválido");
        }

        String jwt = token.substring(7);
        if (!jwtService.isValid(jwt)) {
            return ResponseEntity.status(403).body("Token inválido");
        }
	    
		TenantContext.setTenantId(schema);
		
		if(schema.equals("admin")) {
			
		} else {
			tenantService.executarMigracoes(schema);
		}
	    
	    return ResponseEntity.ok(Boolean.TRUE);
	}

}
