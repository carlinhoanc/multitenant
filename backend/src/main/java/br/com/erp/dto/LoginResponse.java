package br.com.erp.dto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import br.com.erp.admin.model.Usuarios;

public record LoginResponse(String acessToken, Long expiresIn, UUID refreshToken,  Optional<Usuarios> usuario, List<?> schemas) {

}
