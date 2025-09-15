package br.com.erp.repository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.erp.model.RefreshToken;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {

    Optional<RefreshToken> findByIdAndExpiresAtAfter(UUID id, Instant expiresAt);
    
    @Modifying
    @Query(value = "DELETE "
					+ "FROM "
					+ "		 RefreshToken m "
					+ "WHERE m.id = :id ")
    Integer deletePeloId(@Param("id") UUID id);
    
}