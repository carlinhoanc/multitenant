package br.com.erp.configuration;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.GrupoAcessoRepository;
import br.com.erp.admin.repository.UsuariosRepository;
import jakarta.transaction.Transactional;

@Configuration
public class AdminUserConfig implements CommandLineRunner {

	@Autowired
	private GrupoAcessoRepository rGrupoAcesso;
	
	@Autowired
	private UsuariosRepository rUsuarios;
	
	private BCryptPasswordEncoder passwordEncoder;
	
	public AdminUserConfig(
			GrupoAcessoRepository rGrupoAcesso,
			UsuariosRepository rUsuarios,
			BCryptPasswordEncoder passwordEncoder ) {
		this.rGrupoAcesso = rGrupoAcesso;
		this.rUsuarios = rUsuarios;
		this.passwordEncoder = passwordEncoder;
	}
	
	@SuppressWarnings("null")
	@Override
	@Transactional
	public void run(String... args) throws Exception {
		
		GrupoAcessos grupoAcesso = rGrupoAcesso.findByTipo(GrupoAcessos.Values.ADMIN.name());
		List<Usuarios> usuario = rUsuarios.findByGrupoAcesso(grupoAcesso);
		var now = Instant.now();
		
		if(!usuario.isEmpty()) {
			System.out.println("Admin já existe");
		} else {
			var user = new Usuarios();
			user.setNome("Admin");
			user.setSenha(passwordEncoder.encode("123"));
			user.setEmail("admin@admin.com");
			user.setDataAtivacao(now);
			user.setAdministrador(Boolean.TRUE);
			user.setStatus(Boolean.TRUE);
			user.setGrupoAcesso(grupoAcesso);
			user.setSobrenome("Super");
			user.setNomeSocial("Super Adminsitrador");
		
			rUsuarios.save(user);
		}
		
	}
}
