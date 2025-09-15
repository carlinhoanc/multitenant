package br.com.erp.tenant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.tenant.model.Tarefa;
import br.com.erp.tenant.service.PermissaoService;
import br.com.erp.tenant.service.TarefaService;
import br.com.erp.tenant.service.PermissaoService.PermissaoValidacao;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
public class TarefaController {

	@Autowired
	private PermissaoService permissaoService;
    
	@Autowired
	private TarefaService tarefaService;

	@GetMapping
    public List<Tarefa> listar() {
        
		permissaoService.validar("tarefa", PermissaoValidacao::ver);
        
        return tarefaService.listarParaUsuario();
    }

    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
    	
        permissaoService.validar("tarefa", PermissaoValidacao::criar);
        
        return tarefaService.salvar(tarefa);
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        
    	permissaoService.validar("tarefa", PermissaoValidacao::atualizar);
        tarefa.setId(id);
        
        return tarefaService.salvar(tarefa);
    }

    @DeleteMapping("/{id}")
    public Tarefa deletar(@PathVariable Long id) {
    	
        permissaoService.validar("tarefa", PermissaoValidacao::excluir);
        
        return tarefaService.deletar(id);
    }
}
