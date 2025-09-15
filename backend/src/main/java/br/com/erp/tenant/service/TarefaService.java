package br.com.erp.tenant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.erp.tenant.model.Tarefa;
import br.com.erp.tenant.repository.TarefaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TarefaService {

	@Autowired
	private TarefaRepository rTarefa;
	
	public List<Tarefa> listarParaUsuario() {
		
	    return rTarefa.findAll();
	}
	
	public Tarefa salvar(Tarefa tarefa) {
		
		return rTarefa.save(tarefa);
	}

	public Tarefa deletar(Long id) {

		Tarefa tarefa = rTarefa.buscaPeloID(id);
		
		if(tarefa != null) {
			tarefa.setAtivo(false);
			
			return rTarefa.save(tarefa);
		}
		
		throw new RuntimeException("FALHA_DELETAR_TAREFA: " + tarefa);
	}
}
