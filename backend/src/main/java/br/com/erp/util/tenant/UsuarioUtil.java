package br.com.erp.util.tenant;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;

import br.com.erp.tenant.model.GrupoAcessoTenant;
import br.com.erp.tenant.model.PermissaoTenant;
import br.com.erp.tenant.model.UsuarioTenant;

public class UsuarioUtil {

	public static Specification<UsuarioTenant> filtrar(
			String nome,
		    Boolean status,
			LocalDateTime dataInicio, 
			LocalDateTime dataFim) {
		
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (status != null) {
                predicates.add(cb.equal(root.get("ativo"), status));
            }
            
            if (nome != null) {
                Predicate porNome = cb.like(cb.lower(root.get("nome")),"%" + nome.toLowerCase() + "%");
                Predicate porEmail = cb.like(cb.lower(root.get("email")),"%" + nome.toLowerCase() + "%");
                predicates.add(cb.or(porNome, porEmail));
            }
            
            if (dataInicio != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("criadoEm"), dataInicio));
            }
            
            if (dataFim != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("criadoEm"), dataFim));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
	
	public static Specification<PermissaoTenant> filtrarPermissao(
			String componente,
			Boolean criar,
		    Boolean atualizar,
		    Boolean ver,
		    Boolean excluir,
		    GrupoAcessoTenant grupoAcesso) {
		
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (Boolean.TRUE.equals(criar)) {
                predicates.add(cb.equal(root.get("criar"), criar));
            }

            if (Boolean.TRUE.equals(atualizar)) {
                predicates.add(cb.equal(root.get("atualizar"), atualizar));
            }

            if (Boolean.TRUE.equals(ver)) {
                predicates.add(cb.equal(root.get("ver"), ver));
            }

            if (Boolean.TRUE.equals(excluir)) {
                predicates.add(cb.equal(root.get("excluir"), excluir));
            }
            
            if (grupoAcesso != null) {
                predicates.add(cb.equal(root.get("grupoAcesso"), grupoAcesso));
            }
            
            if (componente != null) {
                Predicate porNome = cb.like(cb.lower(root.get("componente")), componente.toLowerCase());
                predicates.add(cb.or(porNome));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
