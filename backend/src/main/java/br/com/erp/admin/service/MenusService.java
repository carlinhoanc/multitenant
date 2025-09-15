package br.com.erp.admin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.erp.admin.dto.MenusPermissoesDTO;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.MenusPermissaoRepository;
import br.com.erp.admin.repository.UsuariosRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class MenusService {

	@Autowired
	private final UsuariosRepository rUsuarios;
	
	@Autowired
	private final MenusPermissaoRepository rMenusPermissao;

	public MenusService(UsuariosRepository rUsuarios, MenusPermissaoRepository rMenusPermissao) {
		super();
		this.rUsuarios = rUsuarios;
		this.rMenusPermissao = rMenusPermissao;
	}

	public List<MenusPermissoesDTO> menus(Long id) {
		
		Optional<Usuarios> usuario = rUsuarios.findById(id);
		List<MenusPermissoesDTO> menusPermissoes= rMenusPermissao.findMenusAdminByStatusTrueMenuPaiNullAdminTruePeloGrupo(usuario.get().getGrupoAcesso());
		
		return menusPermissoes;
	}
	
}
