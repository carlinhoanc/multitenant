package br.com.erp.admin.repository;

import org.springframework.data.domain.Page;

import br.com.erp.admin.dto.UsuarioAdminFilterRequest;
import br.com.erp.admin.dto.UsuarioAdminListDTO;
import br.com.erp.admin.model.Usuarios;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class UsuariosRepositoryImpl implements UsuariosRepositoryCustom  {

	@PersistenceContext
    private EntityManager entityManager;

	@Override

	public Page<UsuarioAdminListDTO> findByFilters(UsuarioAdminFilterRequest filtros, Pageable pageable) {

		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
	    
		CriteriaQuery<UsuarioAdminListDTO> cq = cb.createQuery(UsuarioAdminListDTO.class);
		Root<Usuarios> root = cq.from(Usuarios.class);

        List<Predicate> predicates = new ArrayList<>();

        if (filtros.nome() != null && !filtros.nome().isBlank()) {
        	Expression<String> nomeCompleto = cb.concat(cb.concat(root.get("nome"), " "), root.get("sobrenome"));
            Predicate porNomeCompleto = cb.like(cb.lower(nomeCompleto),"%" + filtros.nome().toLowerCase() + "%");
            Predicate porNomeSocial   = cb.like(cb.lower(root.get("nomeSocial")),"%" + filtros.nome().toLowerCase() + "%");
            predicates.add(cb.or(porNomeCompleto, porNomeSocial));
        }

        if (filtros.status() != null) {
            predicates.add(cb.equal(root.get("status"), filtros.status()));
        }

        if (filtros.dataInicio() != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dataAtivacao"), filtros.dataInicio()));
        }

        if (filtros.dataFim() != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dataAtivacao"), filtros.dataFim()));
        }

        cq.select(cb.construct(
                UsuarioAdminListDTO.class,
                root.get("id"),
                root.get("nome"),
                root.get("sobrenome"),
                root.get("nomeSocial"),
                root.get("email"),
                root.get("administrador"),
                root.get("status"),
                root.get("grupoAcesso"),
                root.get("dataAtivacao"),
                root.get("dataCancelamento")
        ))
        .where(predicates.toArray(new Predicate[0]))
        .orderBy(cb.asc(root.get("nome")));

        TypedQuery<UsuarioAdminListDTO> query = entityManager.createQuery(cq);

        int totalRows = query.getResultList().size();

        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<UsuarioAdminListDTO> resultList = query.getResultList();

        return new PageImpl<>(resultList, pageable, totalRows);
    }
}
