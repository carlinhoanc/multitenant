package br.com.erp.tenant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.erp.tenant.model.CategoriaTarefa;
import br.com.erp.tenant.repository.CategoriaTarefaRepository;
import br.com.erp.tenant.service.CategoriaTarefaService;
import br.com.erp.tenant.service.PermissaoService;
import br.com.erp.tenant.service.PermissaoService.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tarefas_categorias")
@RequiredArgsConstructor
public class CategoriaTarefaController {

	@Autowired
    private CategoriaTarefaRepository rCategoriaTarefa;
    
	@Autowired
    private PermissaoService permissaoService;
	
	@Autowired
	private CategoriaTarefaService service; 

    @GetMapping("/listar")
    public List<CategoriaTarefa> listar() {
        
    	permissaoService.validar("categoria_tarefas", PermissaoValidacao::ver);
        
    	return service.listarTudo();
    }

    @PostMapping
    public CategoriaTarefa criar(@RequestBody CategoriaTarefa categoria) {
        
    	permissaoService.validar("categoria_tarefas", PermissaoValidacao::criar);
        
        return rCategoriaTarefa.save(categoria);
    }

    @PutMapping("/{id}")
    public CategoriaTarefa atualizar(@PathVariable Long id, @RequestBody CategoriaTarefa categoria) {
        
    	permissaoService.validar("categoria_tarefas", PermissaoValidacao::atualizar);
        categoria.setId(id);
        
        return rCategoriaTarefa.save(categoria);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        
    	permissaoService.validar("categoria_tarefas", PermissaoValidacao::excluir);
        rCategoriaTarefa.deleteById(id);
    }
}
