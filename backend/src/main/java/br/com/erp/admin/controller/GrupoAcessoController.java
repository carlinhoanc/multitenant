package br.com.erp.admin.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.service.GrupoAcessoService;

@RestController
@RequestMapping("/grupoacesso")
@PreAuthorize("isAuthenticated()")
public class GrupoAcessoController {
	
	@Autowired
	private final GrupoAcessoService grupoAcessoService;
	
	public GrupoAcessoController(GrupoAcessoService grupoAcessoService) {
		super();
		this.grupoAcessoService = grupoAcessoService;
	}

	@GetMapping("/admin/listar")
	@PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_INTEGRADOR', 'SCOPE_COLABORADOR')")
	public ResponseEntity<List<GrupoAcessos>> listaMenusAdmin() {
		
		List<GrupoAcessos> grupos= grupoAcessoService.listaTodosGruposAdminAtivos();
		
		return ResponseEntity.ok(grupos);
	}
}
