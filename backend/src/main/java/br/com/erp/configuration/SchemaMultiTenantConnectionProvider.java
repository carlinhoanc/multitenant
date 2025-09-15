package br.com.erp.configuration;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import org.hibernate.service.spi.Stoppable;

@SuppressWarnings("rawtypes")
public class SchemaMultiTenantConnectionProvider implements MultiTenantConnectionProvider, Stoppable {

    private static final long serialVersionUID = 1L;

    private DataSource dataSource;

	public SchemaMultiTenantConnectionProvider(DataSource dataSource) {
		super();
		this.dataSource = dataSource;
	}

	@Override
    public Connection getAnyConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public void releaseAnyConnection(Connection connection) throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    @Override
    public Connection getConnection(Object tenantIdentifier) throws SQLException {
        
    	String schema = String.valueOf(tenantIdentifier);
        final Connection connection = getAnyConnection();
        try {
            connection.createStatement().execute("SET search_path TO " + schema);
        } catch (SQLException ex) {
            connection.close();
            throw new SQLException("Não foi possível definir o schema para: " + schema, ex);
        }
        return connection;
    }

    @Override
    public void releaseConnection(Object tenantIdentifier, Connection connection) throws SQLException {
        try {
            connection.createStatement().execute("SET search_path TO public");
        } finally {
            releaseAnyConnection(connection);
        }
    }

    @Override
    public boolean supportsAggressiveRelease() {
        return false;
    }

    @Override
    public boolean isUnwrappableAs(Class<?> unwrapType) {
        return MultiTenantConnectionProvider.class.equals(unwrapType)
            || SchemaMultiTenantConnectionProvider.class.isAssignableFrom(unwrapType);
    }

    @Override
    public <T> T unwrap(Class<T> unwrapType) {
        if (isUnwrappableAs(unwrapType)) {
            return unwrapType.cast(this);
        }
        return null;
    }

    @Override
    public void stop() {
        // Nada a fazer aqui
    }
}