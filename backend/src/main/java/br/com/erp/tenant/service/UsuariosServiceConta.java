package br.com.erp.tenant.service;

import java.time.Instant;
import java.util.Optional;

import org.hibernate.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import br.com.erp.admin.dto.UsuarioAdminCriarDTO;
import br.com.erp.admin.exception.QuantidadeUsuariosExcedidaException;
import br.com.erp.admin.model.ContaUsuario;
import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.ContaUsuarioRepository;
import br.com.erp.admin.repository.ContasRepository;
import br.com.erp.admin.service.UsuariosService;
import br.com.erp.context.TenantContext;
import br.com.erp.tenant.dto.UsuarioContaFilterRequest;
import br.com.erp.tenant.dto.UsuarioContaListDTO;
import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.UsuarioTenant;
import br.com.erp.tenant.repository.GrupoAcessoTenantRepository;
import br.com.erp.tenant.repository.UsuarioTenantRepository;
import br.com.erp.tenant.service.PermissaoService.PermissaoValidacao;
import br.com.erp.util.tenant.UsuarioUtil;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class UsuariosServiceConta {

	@Autowired
	private UsuariosService usuariosServiceAdmin;
	
	@Autowired
	private GrupoAcessoTenantRepository rGrupoAcesso;
	
	@Autowired
	private ContasRepository rContas;
	
	@Autowired
	private ContaUsuarioRepository rContaUser;

	@Autowired
	private UsuarioTenantRepository rUsuarios;
	
	@Autowired
	private PermissaoService permissaoService;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncode;
	
	public UsuariosServiceConta(UsuarioTenantRepository rUsuarios) {
		super();
		this.rUsuarios = rUsuarios;
	}

	public Page<UsuarioContaListDTO> Lista(UsuarioContaFilterRequest filtros) {
		
		Boolean pode = permissaoService.podeAcessar("usuarios_inativos", PermissaoValidacao::ver);
		Pageable pageable = PageRequest.of(filtros.page(), filtros.size());
		Page<UsuarioTenant> page;
		
		if(pode.equals(Boolean.FALSE)) {
			page = rUsuarios.findAll(UsuarioUtil.filtrar(filtros.nome(),true,filtros.dataInicio(),filtros.dataFim()), pageable);
		} else {
			page = rUsuarios.findAll(UsuarioUtil.filtrar(filtros.nome(),filtros.status(),filtros.dataInicio(),filtros.dataFim()), pageable);
		}

        return page.map(u -> new UsuarioContaListDTO(
                u.getId(),
                u.getNome(),
                u.getEmail(),
                u.getAtivo(),
                u.getGrupoAcesso(),
                u.getCriadoEm()
        ));
	}
	
	@SuppressWarnings("null")
	@Transactional
	public UsuarioTenant create(UsuarioAdminCriarDTO dto) {
		
		String tenant = TenantContext.getTenantId();
		Optional<Contas> conta = rContas.buscaContaPeloSchema(tenant);
		if (conta.isPresent()) {
			Optional<UsuarioTenant> usuario = rUsuarios.findByEmail(dto.email());
			if(usuario.isPresent()) {
				return null;
			} 
			
			Optional<GrupoAcessoTenant> ga = rGrupoAcesso.findById(dto.grupoAcesso().longValue());
			Usuarios obj = usuariosServiceAdmin.create(novoDTO(dto));
			if (obj == null) {
				if(dto.status().equals(Boolean.TRUE)) {
					usuariosServiceAdmin.reativarUsuario(dto.email());
				}
			}
			
			UsuarioTenant user = new UsuarioTenant();
			user.setAtivo(dto.status());
			user.setEmail(dto.email());
			user.setNome(dto.nome());
			user.setNomeSocial(dto.nomeSocial());
			user.setSobrenome(dto.sobrenome());
			user.setGrupoAcesso(ga.get());
			user.setCriadoEm(Instant.now());

			ContaUsuario contaUser = new ContaUsuario();
			contaUser.setConta(conta.get());
			contaUser.setStatus(true);
			contaUser.setUsuario(obj);
			
			Long totalUsuarios = rUsuarios.totalAtivos();
			if(dto.status().equals(Boolean.TRUE)) {
				totalUsuarios++;
			}
			if(totalUsuarios > conta.get().getQuantidadeUsuarios()) {
				throw new QuantidadeUsuariosExcedidaException("ATINGIDO_QUANTIDADE_MAXIMA_PARA_CONTA");
			}
			
			rContaUser.delete(contaUser);
			rContaUser.updatePelaContaUsuario(Boolean.TRUE, conta.get(), obj);
			rUsuarios.save(user);
			
			return user;
		} else {
			throw new RuntimeException("CONTA_NAO_EXISTE" + tenant.toUpperCase());
		}
	}
	
	public Boolean atigiuLimite() {
		
		Long totalUsuarios = rUsuarios.totalAtivos();
		String tenant = TenantContext.getTenantId();
		Optional<Contas> conta = rContas.buscaContaPeloSchema(tenant);
		
		if(totalUsuarios >= conta.get().getQuantidadeUsuarios()) {
			return false;
		}
		
		return true;
	}
	
	public UsuarioContaListDTO buscaUsuario(@Valid Long id) {
		
		Optional<UsuarioContaListDTO> user = rUsuarios.buscaPeloId(id);

		return user.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! ID: " + id, user));
	}
	
	@Transactional
	public UsuarioTenant update(Long id, @Valid UsuarioAdminCriarDTO dto) {
		
		String tenant = TenantContext.getTenantId();
		Optional<Contas> conta = rContas.buscaContaPeloSchema(tenant);
		
		if (conta.isPresent()) {
			Usuarios usuario = usuariosServiceAdmin.buscaUsuarioPeloEmail(dto.email());
						
			if (StringUtils.hasText(dto.senha())) {
				usuario.setSenha(passwordEncode.encode(dto.senha()));
			}
			
			if(dto.status().equals(true)) {
				usuario.setDataCancelamento(null);
				ContaUsuario cu = new ContaUsuario();
				cu.setConta(conta.get());
				cu.setUsuario(usuario);
				cu.setStatus(true);
				rContaUser.save(cu);
			} else {
				rContaUser.deletaPelaContaUsuario(conta.get(), usuario);
			}
			usuariosServiceAdmin.save(usuario);
			
			Optional<GrupoAcessoTenant> ga = rGrupoAcesso.findById(dto.grupoAcesso().longValue());
			
			Optional<UsuarioTenant> user = rUsuarios.findByEmail(dto.email());
			user.get().setAtivo(dto.status());
			user.get().setEmail(dto.email());
			user.get().setNome(dto.nome());
			user.get().setNomeSocial(dto.nomeSocial());
			user.get().setSobrenome(dto.sobrenome());
			user.get().setGrupoAcesso(ga.get());
			user.get().setCriadoEm(Instant.now());
			
			Long totalUsuarios = rUsuarios.totalAtivos();
			if(dto.status().equals(user.get().getAtivo())) {
				totalUsuarios--;
			} else {
				
			}

			if(totalUsuarios >= conta.get().getQuantidadeUsuarios()) {
				throw new RuntimeException("ESSE_USUARIO_NAO_PODE_SER_ATIVADO_ATINGIDO_O_LIMITE_CONTRATADO");
			}
			
			return rUsuarios.save(user.get());
			
		} else {
			throw new RuntimeException("CONTA_NAO_EXISTE" + tenant.toUpperCase());
		}
	}
	
	@Transactional
	public UsuarioTenant delete(Long id) {
		
		Optional<UsuarioTenant> usuario = rUsuarios.findById(id);
		String tenant = TenantContext.getTenantId();
		Optional<Contas> conta = rContas.buscaContaPeloSchema(tenant);
		
		if(usuario.isPresent()) {
			
			Usuarios usuarioAdmin = usuariosServiceAdmin.buscaUsuarioPeloEmail(usuario.get().getEmail());
			
			usuario.get().setId(id);
			usuario.get().setAtivo(false);
			usuario.get().setDataCancelamento(Instant.now());
			
			rContaUser.deletaPelaContaUsuario(conta.get(), usuarioAdmin);
			
			return rUsuarios.save(usuario.get());
		} else {
			throw new RuntimeException("USUARIO_NAO_EXISTE");
		}
	}
	
	private UsuarioAdminCriarDTO novoDTO(UsuarioAdminCriarDTO novoDTO) {
		
		return new UsuarioAdminCriarDTO(
				novoDTO.id(),
				novoDTO.nome(),
				novoDTO.senha(),
				novoDTO.sobrenome(),
				novoDTO.nomeSocial(),
				novoDTO.email(),
				false, true, null, Instant.now(), null);
	}
}
