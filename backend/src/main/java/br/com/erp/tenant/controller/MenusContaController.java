package br.com.erp.tenant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.tenant.dto.MenusContaDTO;
import br.com.erp.tenant.service.MenusContaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/menus_conta")
@RequiredArgsConstructor
public class MenusContaController {
    
    @Autowired
    private MenusContaService serviceMenusConta;

    @GetMapping("/listar")
	public ResponseEntity<List<MenusContaDTO>> listaMenusAdmin() {
		
		List<MenusContaDTO> menus= serviceMenusConta.menus("");
		
		return ResponseEntity.ok(menus);
	}
}
