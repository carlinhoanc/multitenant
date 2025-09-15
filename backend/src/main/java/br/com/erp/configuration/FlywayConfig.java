package br.com.erp.configuration;

import javax.sql.DataSource;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.List;


@Slf4j
@Configuration
public class FlywayConfig implements CommandLineRunner {

    private final DataSource dataSource;

    @Value("${flyway.schemas.admin:admin}")
    private String adminSchema;

    public FlywayConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {
        migrateAdminSchema();
        migrateTenantSchemas(buscarSchemasDosTenants());
    }

    private void migrateAdminSchema() {
    	
    	Flyway flyway = Flyway.configure()
                .schemas(adminSchema)
                .locations("classpath:db/migration/admin")
                .dataSource(dataSource)
                .baselineOnMigrate(true)
                .load();
    	
    	flyway.repair(); 
    	flyway.migrate();
    }

    private void migrateTenantSchemas(List<String> tenants) {
        
    	for (String schema : tenants) {
        	Flyway flyway = Flyway.configure()
                    .schemas(schema)
                    .locations("classpath:db/migration/tenant")
                    .dataSource(dataSource)
                    .baselineOnMigrate(true)
                    .load();

        	flyway.repair(); 
        	flyway.migrate();
        }
    }

    private List<String> buscarSchemasDosTenants() {
    	
        // TODO: Buscar nomes dos schemas tenants existentes no banco (via JDBC)
        return List.of(); // retorno vazio inicial
    }
}