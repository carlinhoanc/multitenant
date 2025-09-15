package br.com.erp.admin.service;

import java.sql.SQLException;
import java.time.Instant;
import java.util.Optional;

import org.hibernate.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import br.com.erp.admin.dto.ContaDTO;
import br.com.erp.admin.dto.ContasFilterRequest;
import br.com.erp.admin.model.ContaUsuario;
import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.ContaUsuarioRepository;
import br.com.erp.admin.repository.ContasRepository;
import br.com.erp.admin.repository.GrupoAcessoRepository;
import br.com.erp.admin.repository.UsuariosRepository;
import br.com.erp.util.SchemaUtil;
import jakarta.transaction.Transactional;
import org.springframework.jdbc.core.JdbcTemplate;
import jakarta.validation.Valid;

@Service
public class ContasService {
	    
	@Autowired 
	private ContaUsuarioRepository rContaUsuario;
	
	@Autowired
	private GrupoAcessoRepository rGrupoAcesso;
    
	@Autowired 
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private ContasRepository rContas;
	
	@Autowired
	private UsuariosRepository rUsuarios;
	
	@Autowired
	private TenantService tenantService;
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	
	public ContasService(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Transactional
	public Contas create(@Valid Contas objDTO, JwtAuthenticationToken jwtAuth) {
		
		Long user_id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Usuarios usuarios = rUsuarios.buscaUsuarioPeloID(user_id);
		
		var now = Instant.now();
		objDTO.setCriadoPor(usuarios);
		objDTO.setLixeira(false);
		objDTO.setDataAtivacao(now);
		
		Contas novaConta = rContas.save(novaConta(objDTO));
		
		String schemaName = SchemaUtil.sanitize("conta_" + objDTO.getNome() + "_" + novaConta.getId());
		novaConta.setSchemaName(schemaName);
		update(novaConta.getId(), novaConta, jwtAuth);
		
		GrupoAcessos grupoAcesso = rGrupoAcesso.findByTipo(GrupoAcessos.Values.USUARIOS.name());
		Optional<Usuarios> usuario = rUsuarios.findByEmail(novaConta.getEmail());
		Usuarios user = new Usuarios();
		
		// Relacionar usuário à conta
        ContaUsuario rel = new ContaUsuario();
        Usuarios userConta = new Usuarios();
        
		if(usuario.isEmpty()) {
			user.setEmail(novaConta.getEmail());
			user.setNome(novaConta.getNome());
			user.setSenha(passwordEncoder.encode("123"));
			user.setDataAtivacao(now);
			user.setAdministrador(Boolean.TRUE);
			user.setStatus(Boolean.TRUE);
			user.setGrupoAcesso(grupoAcesso);
			user.setSobrenome("");
			user.setNomeSocial(novaConta.getNome());
			
			rUsuarios.save(user);
			rel.setUsuario(user);
			userConta = user;
			
		} else {
			rel.setUsuario(usuario.get());
			userConta = usuario.get();
		} 
		rel.setConta(novaConta);
        rel.setStatus(Boolean.TRUE);

        rContaUsuario.save(rel);
        
        // 4. Criar schema no banco
        tenantService.criarSchemaTenant(schemaName);
        tenantService.executarMigracoes(schemaName);

        // 5. Criar empresa e usuário no schema do tenant
        tenantService.inserirEmpresaInicial(novaConta);
        tenantService.inserirUsuarioInicial(schemaName, userConta);
		
		return novaConta;
	}
	
	@Transactional
	public Contas update(Long id, @Valid Contas conta, JwtAuthenticationToken jwtAuth) {
		
		Long user_id = Long.parseLong(jwtAuth.getToken().getId().toString());
		Usuarios usuarios = rUsuarios.buscaUsuarioPeloID(user_id);
		conta.setCriadoPor(usuarios);
		
		conta.setId(id);
		Contas oldConta = findById(id);
		oldConta = novaConta(conta);
		
		return rContas.save(oldConta);
	}
	
	@Transactional
	public Contas desativar(Long id, @Valid Contas conta) {
		
		conta.setId(id);
		conta.setLixeira(true);
		conta.setStatus(false);
		conta.setDataCancelamento(Instant.now());
		Contas oldConta = findById(id);
		oldConta = novaConta(conta);
		
		return rContas.save(oldConta);
	}
	
	@Transactional
	public String delete(Long id, @Valid Contas conta) {
		
		try {
			if(dropSchema(conta.getSchemaName())) {
				rContaUsuario.deleleTodosPelaConta(conta);
				rContas.delete(conta);
			} else {
			
				return "FALHA_EXCLUIR_CONTA";
			}
		} catch (Exception e) {
			
			return "FALHA_EXCLUIR_CONTA";
		}
		
		return "CONTA_EXCLUIDA";
	}
	
	public ContaDTO buscaConta(@Valid Long id) {
		
		Optional<ContaDTO> conta = rContas.findContaPeloID(id);
		
		return conta.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! ID: " + id, conta));
	}
	
	public Contas findById(@Valid Long id) {
		
		Optional<Contas> conta = rContas.findById(id);
		
		return conta.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! ID: " + id, conta));
	}
	
	public Page<Contas> Lista(ContasFilterRequest filtros, Usuarios user, JwtAuthenticationToken jwtAuth) {

		String scopo = jwtAuth.getAuthorities().toString();
		Pageable pageable = PageRequest.of(filtros.page(), filtros.size());
	
		if(scopo.equals("[SCOPE_ADMIN]")) {
			
			return rContas.findByFilters(
					filtros.nome(),
					filtros.status(),
		            filtros.dataFim(),
		            filtros.dataInicio(),
		            Boolean.TRUE,
		            user,
		            pageable);
		} else {
		
			return rContas.findByFilters(
					filtros.nome(),
					filtros.status(),
		            filtros.dataFim(),
		            filtros.dataInicio(),
		            Boolean.FALSE,
		            user,
		            pageable);	
		}
		
	}
	
	private Contas novaConta(Contas objDTO) {
		
		Contas conta = new Contas();
		
		if(objDTO.getId() != null) {
			conta.setId(objDTO.getId());
			conta.setSchemaName(objDTO.getSchemaName());
			conta.setDataAtivacao(Instant.now());
		}
		
		if(objDTO.getStatus().equals(true)) {
			conta.setDataCancelamento(null);
		} else {
			conta.setDataCancelamento(Instant.now());
		}
		conta.setCriadoPor(objDTO.getCriadoPor());
		conta.setDataAtivacao(objDTO.getDataAtivacao());
		conta.setNome(objDTO.getNome());
		conta.setEmail(objDTO.getEmail());
		conta.setQuantidadeUsuarios(objDTO.getQuantidadeUsuarios());
		conta.setStatus(objDTO.getStatus());
		conta.setLixeira(objDTO.getLixeira());
		
		return conta;
	}

	@Transactional
    public Boolean dropSchema(String schemaName) throws SQLException {

		String sql = "DROP SCHEMA IF EXISTS " + schemaName + " CASCADE";
		try {
			jdbcTemplate.execute(sql);
		} catch (Exception e) {
			return Boolean.FALSE;
		}
		
		return Boolean.TRUE;
	}
	
}
