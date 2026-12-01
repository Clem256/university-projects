// File: src/sortieminibus/dao/IMiniBusDAO.java

package sortieminibus.dao;

import java.sql.Connection;
import java.util.List;
import sortieminibus.metier.MiniBus;


public interface IMiniBusDAO {

    void setConnection(Connection connection);

    List<MiniBus> getMiniBusMetier();
}
