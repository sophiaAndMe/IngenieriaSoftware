package ingsoftware.data.config;

import javax.sql.DataSource;

/**
 * Abstracción para obtener un DataSource. Permite inyección y pruebas.
 */
public interface DataSourceProvider {
    DataSource get();
}
