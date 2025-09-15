package br.com.erp.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.admin.dto.MenusPermissoesDTO;
import br.com.erp.admin.model.Menus;
import br.com.erp.admin.repository.MenusRepository;
import br.com.erp.admin.service.MenusService;
import br.com.erp.context.TenantContext;

@RestController
@RequestMapping("/menus")
@PreAuthorize("isAuthenticated()")
public class MenusController {

	@Autowired
	private final MenusRepository rMenus;
	
	@Autowired
	private final MenusService menusService;
	
	public MenusController(MenusRepository rMenus, MenusService menusService) {
		this.rMenus = rMenus;
		this.menusService = menusService;
	}
	
	@GetMapping("/listar")
	public ResponseEntity<List<MenusPermissoesDTO>> listaMenusAdmin(JwtAuthenticationToken jwtAuth) {
		
		Long id = Long.parseLong(jwtAuth.getToken().getId().toString());
		TenantContext.setTenantId("admin");
		List<MenusPermissoesDTO> menus= menusService.menus(id);
		TenantContext.clear();
		
		return ResponseEntity.ok(menus);
	}
	
	@Transactional
	@PostMapping("/criar")
	@PreAuthorize("hasAuthority('SCOPE_ADMIN')")
	public ResponseEntity<String> novoMenuAdmin(@RequestBody Menus dto) {
		
		var menu = new Menus();
		menu.setAdmin(Boolean.TRUE);
		menu.setIcon(dto.getIcon());
		menu.setMenuPai(null);
		menu.setName(dto.getName());
		menu.setNome(dto.getNome());
		menu.setPermissoes(dto.getPermissoes());
		menu.setRoute(dto.getRoute());
		menu.setStatus(Boolean.TRUE);
		menu.setType(dto.getType());
		
		rMenus.save(menu);
		
		return new ResponseEntity<>("MENU_CADASTRADO_COM_SUCESSO", HttpStatus.OK);
		
	}
	
}
