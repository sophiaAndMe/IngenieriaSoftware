package ingsoftware.data.config;

import javax.sql.DataSource;

/**
 * Implementación que construye el DataSource desde variables de entorno (o defaults).
 */
public final class EnvDataSourceProvider implements DataSourceProvider {

    private final DataSource dataSource;

    public EnvDataSourceProvider() {
        this.dataSource = DataSourceConfig.createDataSource();
    }

    @Override
    public DataSource get() {
        return dataSource;
    }
}
