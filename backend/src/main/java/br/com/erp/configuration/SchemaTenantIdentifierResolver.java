package br.com.erp.configuration;

import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;

import br.com.erp.context.TenantContext;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;

@SuppressWarnings({ "rawtypes", "unused" })
public class SchemaTenantIdentifierResolver implements CurrentTenantIdentifierResolver {
    
	private static final String DEFAULT_TENANT = "admin";

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenant = TenantContext.getTenantId();
        return (tenant != null) ? tenant : DEFAULT_TENANT;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}