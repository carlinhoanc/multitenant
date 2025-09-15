package br.com.erp.controller;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.admin.model.GrupoAcessos;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.ContaUsuarioRepository;
import br.com.erp.admin.repository.UsuariosRepository;
import br.com.erp.context.TenantContext;
import br.com.erp.dto.LoginRequest;
import br.com.erp.dto.LoginResponse;
import br.com.erp.dto.RefreshTokenRequest;
import br.com.erp.model.RefreshToken;
import br.com.erp.repository.RefreshTokenRepository;
import br.com.erp.service.AuthenticationService;

@RestController
@RequestMapping("/auth")
public class TokenController {
	
	@Value("1d")
    private Duration refreshTokenTtl;

	private final JwtEncoder jwtEncoder;
	
	@Autowired
	private final UsuariosRepository rUsuario;
	
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private final ContaUsuarioRepository contaUsuarioRepository;
	
	@Autowired
    private final AuthenticationService authenticationService;
    
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    
    private Long expiresIn = 7200L;
    
	public TokenController(
			JwtEncoder jwtEncoder,
			UsuariosRepository rUsuario,
			ContaUsuarioRepository contaUsuarioRepository,
			BCryptPasswordEncoder bCryptPasswordEncoder,
			AuthenticationService authenticationService
			) {
		this.rUsuario = rUsuario;
		this.jwtEncoder = jwtEncoder;
		this.passwordEncoder = bCryptPasswordEncoder;
		this.authenticationService = authenticationService;
		this.contaUsuarioRepository = contaUsuarioRepository;
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login (@RequestBody LoginRequest loginRequest) {
		
		TenantContext.setTenantId("admin");
		Optional<Usuarios> usuario = rUsuario.findByEmail(loginRequest.username());
		
		if(usuario.isEmpty() || !usuario.get().isLoginorrect(loginRequest, passwordEncoder)) {
			return new ResponseEntity<>("USUARIO_OU_SENHA_INVALIDO", HttpStatus.UNPROCESSABLE_ENTITY);
		}
		
		if(usuario.get().getStatus().equals(Boolean.FALSE)) {
			return new ResponseEntity<>("USUARIO_BLOQUEADO", HttpStatus.FORBIDDEN);
		}
		
		var now = Instant.now();
		var scopes = usuario.get().getGrupoAcesso().getTipo();
		var claims = JwtClaimsSet.builder()
				.issuer("erp")
				.id(usuario.get().getId().toString())
				.subject(usuario.get().getEmail())
				.issuedAt(now)
				.expiresAt(now.plusSeconds(expiresIn))
				.claim("scope", scopes)
				.build();
		
		var jwtValue = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
		
		RefreshToken refreshToken = new RefreshToken();
		refreshToken.setUsuario(usuario.get());
		refreshToken.setCreatedAt(Instant.now());
		refreshToken.setExpiresAt(Instant.now().plus(refreshTokenTtl));
		refreshTokenRepository.save(refreshToken);
		
		Usuarios user = rUsuario.busaUsuarioPeloEmail(loginRequest.username());
		if(user.getGrupoAcesso().getTipo().equals(GrupoAcessos.Values.ADMIN.name())) {
			List<?> schemas = contaUsuarioRepository.buscaContasPorUsuario(null);
			
			return ResponseEntity.ok(new LoginResponse(jwtValue, expiresIn, refreshToken.getId(), usuario, schemas));
		} else {
			List<?> schemas = contaUsuarioRepository.buscaContasPorUsuario(user);
			
			return ResponseEntity.ok(new LoginResponse(jwtValue, expiresIn, refreshToken.getId(), usuario, schemas));		
		}
		
	}
	
	@Transactional
	@PostMapping("/refresh")
	public ResponseEntity<LoginResponse> refreshToken(@RequestBody RefreshTokenRequest refreshToken) {
	
		TenantContext.setTenantId("admin");
		UUID rToken = UUID.fromString(refreshToken.refreshToken());
		
		final var refreshTokenEntity = refreshTokenRepository.findByIdAndExpiresAtAfter(rToken, Instant.now())
                .orElseThrow(() -> new BadCredentialsException("Invalid or expired refresh token"));
		Optional<Usuarios> usuario = rUsuario.findByEmail(refreshTokenEntity.getUsuario().getEmail());
		
		var issuedAt = Instant.now();
		var scopes = usuario.get().getGrupoAcesso().getTipo();
		var claimsSet = JwtClaimsSet.builder()
					.id(refreshTokenEntity.getUsuario().getId().toString())
	                .subject(usuario.get().getEmail())
	                .issuer("erp")
	                .issuedAt(issuedAt)
	                .expiresAt(issuedAt.plusSeconds(expiresIn))
	                .claim("scope", scopes)
	                .build();
	    
		var newAccessToken = jwtEncoder.encode(JwtEncoderParameters.from(claimsSet)).getTokenValue();
		
		Usuarios user = rUsuario.busaUsuarioPeloEmail(refreshTokenEntity.getUsuario().getEmail());
		List<?> schemas = contaUsuarioRepository.buscaContasPorUsuario(user);
		
		return ResponseEntity.ok(new LoginResponse(newAccessToken, expiresIn, rToken, usuario, schemas));
    }

	@Transactional
	@PostMapping("/logout")
	public ResponseEntity<String> revokeToken(@RequestBody RefreshTokenRequest refreshToken) {
       
		TenantContext.setTenantId("admin");
    	authenticationService.revokeRefreshToken(refreshToken.refreshToken());

        return ResponseEntity.noContent().build();
    }
}
