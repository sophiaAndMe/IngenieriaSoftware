package ingsoftware;

import ingsoftware.data.config.DataSourceProvider;
import ingsoftware.data.config.DatabaseClient;
import ingsoftware.data.config.EnvDataSourceProvider;

public final class DbCheck {

    public static void main(String[] args) {
        DataSourceProvider provider = new EnvDataSourceProvider();
        DatabaseClient client = new DatabaseClient(provider.get());
        boolean ok = client.testConnection();
        if (ok) {
            System.out.println("DB connection OK");
            System.exit(0);
        } else {
            System.err.println("DB connection FAILED");
            System.exit(1);
        }
    }

}
