package br.com.erp.tenant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.tenant.model.Empresa;
import br.com.erp.tenant.repository.EmpresaRepository;
import br.com.erp.tenant.service.PermissaoService;
import br.com.erp.tenant.service.PermissaoService.PermissaoValidacao;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/empresa")
@RequiredArgsConstructor
public class EmpresaController {

    @Autowired
	private EmpresaRepository empresaRepository;

    @Autowired
    private PermissaoService permissaoService;

    @GetMapping
    public Empresa buscar() {
    	
        permissaoService.validar("empresa", PermissaoValidacao::ver);
        
        return empresaRepository.findById(1L).orElse(null);
    }

    @PutMapping
    public Empresa atualizar(@RequestBody Empresa empresa) {
        
    	permissaoService.validar("empresa", PermissaoValidacao::atualizar);
        empresa.setId(1L);
        
        return empresaRepository.save(empresa);
    }
}
