package br.com.erp.admin.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.Usuarios;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContasRepositoryImpl implements ContasRepositoryCustom {

    @PersistenceContext
    private EntityManager em;
    
    @Override
    public Page<Contas> findByFilters(
    		
    		String nome, 
    		Boolean status, 
    		LocalDate dataInicio, 
    		LocalDate dataFim,
    		Boolean ehAdmin,
    		Usuarios user,
    		Pageable pageable) {
        
    	CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Contas> cq = cb.createQuery(Contas.class);
        Root<Contas> root = cq.from(Contas.class);

        List<Predicate> predicates = new ArrayList<>();

        if (nome != null && !nome.isEmpty()) {
            predicates.add(cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
        }
        if (status != null) {
            predicates.add(cb.equal(root.get("status"), status));
        }
        if (dataInicio != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dataAtivacao"), dataInicio));
        }
        if (dataFim != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dataAtivacao"), dataFim));
        }
        
        if(ehAdmin.equals(false)) {
        	predicates.add(cb.notEqual(root.get("lixeira"), Boolean.TRUE));
        	predicates.add(
        			cb.or(cb.equal(root.get("criadoPor"), user), 
					cb.equal(root.get("email"), user.getEmail())));
        }

        cq.where(predicates.toArray(new Predicate[0]));
        cq.orderBy(cb.asc(root.get("nome")));

        TypedQuery<Contas> query = em.createQuery(cq);

        int totalRows = query.getResultList().size();

        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<Contas> resultList = query.getResultList();

        return new PageImpl<>(resultList, pageable, totalRows);
    }
}
