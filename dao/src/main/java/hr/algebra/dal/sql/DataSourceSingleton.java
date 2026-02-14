package hr.algebra.dal.sql;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author Domagoj
 */
public class DataSourceSingleton {

    private static final String PATH = "/config/db.properties";

    private static final String SERVER_NAME = "SERVER_NAME";
    private static final String DATABASE_NAME = "DATABASE_NAME";
    private static final String USER = "USER";
    private static final String PASSWORD = "PASSWORD";

    private static SQLServerDataSource dataSource; //instanca

    private DataSourceSingleton() {
    }

    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            dataSource = createDataSource();
        }
        return dataSource.getConnection();
    }

    private static SQLServerDataSource createDataSource() {
        Properties properties = new Properties();

        try (InputStream is = DataSourceSingleton.class.getResourceAsStream(PATH)) {
            if (is == null) {
                throw new RuntimeException("Cannot find " + PATH);
            }

            properties.load(is);

            SQLServerDataSource ds = new SQLServerDataSource();
            ds.setServerName(properties.getProperty(SERVER_NAME));
            ds.setDatabaseName(properties.getProperty(DATABASE_NAME));
            ds.setUser(properties.getProperty(USER));
            ds.setPassword(properties.getProperty(PASSWORD));

            ds.setTrustServerCertificate(true);

            
            return ds;

        } catch (Exception e) {
            throw new RuntimeException("Cannot create datasource", e);
        }
    }

}
