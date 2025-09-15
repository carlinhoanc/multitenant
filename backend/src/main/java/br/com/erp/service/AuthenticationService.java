package br.com.erp.service;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import br.com.erp.admin.model.Usuarios;
import br.com.erp.admin.repository.UsuariosRepository;
import br.com.erp.dto.AuthenticationRequestDto;
import br.com.erp.dto.AuthenticationResponseDto;
import br.com.erp.model.RefreshToken;
import br.com.erp.repository.RefreshTokenRepository;
import br.com.erp.security.JwtService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class AuthenticationService {
	
	@Value("1d")
    private Duration refreshTokenTtl;

	@Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UsuariosRepository uRepository;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    public AuthenticationResponseDto authenticate(final AuthenticationRequestDto request) {
        
    	final var authToken = UsernamePasswordAuthenticationToken.unauthenticated(request.username(), request.password());
        authenticationManager.authenticate(authToken);

        final var accessToken = jwtService.generateToken(request.username());

        final Usuarios user = uRepository.findByEmail(request.username()).orElseThrow();

        var refreshToken = new RefreshToken();
        refreshToken.setUsuario(user);
        refreshToken.setExpiresAt(Instant.now().plus(refreshTokenTtl));
        refreshTokenRepository.save(refreshToken);

        return new AuthenticationResponseDto(accessToken, refreshToken.getId());
    }

    /**
     * 
     * @param refreshToken
     * @return
     */
    public AuthenticationResponseDto refreshToken(UUID refreshToken) {
        
    	final var refreshTokenEntity = refreshTokenRepository.findByIdAndExpiresAtAfter(refreshToken, Instant.now())
                .orElseThrow(() -> new BadCredentialsException("Invalid or expired refresh token"));

        final var newAccessToken = jwtService.generateToken(refreshTokenEntity.getUsuario().getNome());
        
        return new AuthenticationResponseDto(newAccessToken, refreshToken);
    }

    /**
     * 
     * @param refreshToken
     */
    public void revokeRefreshToken(String refreshToken) {
    	
    	
        refreshTokenRepository.deletePeloId(validateRefreshTokenFormat(refreshToken));
    }
    
    /**
     * 
     * @param refreshToken
     * @return
     */
    private UUID validateRefreshTokenFormat(String refreshToken) {
    	
        try {
         
        	return UUID.fromString(refreshToken);
        } catch (IllegalArgumentException e) {
            
        	throw new BadCredentialsException("INVALIDO_OU_EXPIRADO_TOKEN_REFRESH");
        }
    }
}