package sortieminibus.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Properties;
import oracle.jdbc.pool.OracleDataSource;

/**
 * Singleton factory for creating an Oracle DataSource.
 */
public class OracleDataSourceDAO extends OracleDataSource {
    private static OracleDataSourceDAO ods;

    private OracleDataSourceDAO() throws SQLException {
    }

    public static OracleDataSourceDAO getOracleDataSourceDAO() {
        if (ods == null) {
            try (FileInputStream fichier = new FileInputStream(".\\src\\sortieminibus.dao.oracle\\connexion.properties")) {
                Properties props = new Properties();
                props.load(fichier);
                ods = new OracleDataSourceDAO();
                ods.setDriverType(props.getProperty("pilote"));
                ods.setPortNumber(Integer.parseInt(props.getProperty("port")));
                ods.setServiceName(props.getProperty("service"));
                ods.setUser(props.getProperty("user"));
                ods.setPassword(props.getProperty("pwd"));
                ods.setServerName(props.getProperty("serveur"));
            } catch (SQLException | IOException ex) {
                System.out.println("erreur lors de la connexion :" + ex.getMessage());
            }
        }
        return ods;
    }
}
