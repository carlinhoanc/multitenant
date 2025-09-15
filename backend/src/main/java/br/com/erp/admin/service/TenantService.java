package br.com.erp.admin.service;

import java.sql.Statement;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.erp.admin.model.Contas;
import br.com.erp.admin.model.Usuarios;
import br.com.erp.context.TenantContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TenantService {

	@Autowired
    private DataSource dataSource;
    
	@Autowired
	private JdbcTemplate jdbcTemplate;

    @PersistenceContext
    private EntityManager entityManager;

    public void criarSchemaTenant(String schemaName) {
        
        try (Connection conn = dataSource.getConnection()) {
            Statement stmt = null;
            try {
                stmt = conn.createStatement();
                stmt.execute("CREATE SCHEMA IF NOT EXISTS " + schemaName);
                
                System.out.println("✅ Schema ' " + schemaName + "' criado com sucesso");
            } finally {
                if (stmt != null) {
                    try {
                        stmt.close();
                    } catch (SQLException ignore) {}
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar schema: " + schemaName, e);
        }
    }

    public void executarMigracoes(String schemaName) {
        
    	Flyway.configure()
                .schemas(schemaName)
                .locations("classpath:db/migration/tenancy")
                .dataSource(dataSource)
                .baselineOnMigrate(true)
                .load()
                .migrate();
    	System.out.println("✅ Migração Flyway concluída para schema " + schemaName);
    }

    @Transactional
    public void inserirEmpresaInicial(Contas conta) {

    	try {
            TenantContext.setTenantId(conta.getSchemaName());
            jdbcTemplate.execute("SET SCHEMA '" + conta.getSchemaName() + "'");

            String sql = "INSERT INTO empresa (id, nome, email, criado_em) VALUES (1, ?, ?, now())";

            jdbcTemplate.update(sql, conta.getNome(), conta.getEmail());
            
            System.out.println("✅ Empresa inicial inserida no schema " + conta.getSchemaName());
        } finally {
        	TenantContext.clear();
        }
    }

    @Transactional
    public void inserirUsuarioInicial(String schema, Usuarios usuario) {
        
    	try {
            TenantContext.setTenantId(schema);
            jdbcTemplate.execute("SET SCHEMA '" + schema + "'");

            String sql = "INSERT INTO usuario (id, nome, email, grupo_acesso_id, ativo, criado_em) VALUES (1, ?, ?, 1, true, now())";

            jdbcTemplate.update(sql,
                    usuario.getNome(),
                    usuario.getEmail()
            );
            
            System.out.println("✅ Usuário inicial inserido no schema " + schema);
        } finally {
            TenantContext.clear();
        }
    }
}
