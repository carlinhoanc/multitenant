package br.com.erp.tenant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.erp.tenant.model.CategoriaTarefa;
import br.com.erp.tenant.repository.CategoriaTarefaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaTarefaService {

	@Autowired
	private CategoriaTarefaRepository rCategoriaTarefa;
	
	public List<CategoriaTarefa> listarTudo() {
		
		List<CategoriaTarefa> lista = rCategoriaTarefa.findAll(); 
		
	    return lista;
	}
}
