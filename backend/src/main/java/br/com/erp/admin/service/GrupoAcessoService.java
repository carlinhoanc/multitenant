package br.com.erp.admin.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.repository.GrupoAcessoRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class GrupoAcessoService {

	@Autowired
	private final GrupoAcessoRepository rGrupoAcesso;

	public GrupoAcessoService(GrupoAcessoRepository rGrupoAcesso) {
		super();
		this.rGrupoAcesso = rGrupoAcesso;
	}
	

	public List<GrupoAcessos> listaTodosGruposAdminAtivos() {
		
		List<GrupoAcessos> grupos = rGrupoAcesso.findAllUGrupoAcessosByStatusTrue();
		
		return grupos;
	}
	
}
