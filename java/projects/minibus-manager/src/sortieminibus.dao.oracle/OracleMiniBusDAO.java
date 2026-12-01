package appli.dao.oracle;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import sortieminibus.dao.IMiniBusDAO;
import sortieminibus.metier.MiniBus;

public class OracleMiniBusDAO implements IMiniBusDAO {

    private Connection connexionBD;

    @Override
    public void setConnection(Connection connection) {
        this.connexionBD = connection;

    }

    @Override
    public List<MiniBus> getMiniBusMetier() {
        List<MiniBus> listeMiniBus = new ArrayList<>();
        String query = "SELECT nominibus, capacite FROM MiniBus";
        System.out.println(query);
        try (Statement stmt = connexionBD.createStatement(); ResultSet rset = stmt.executeQuery(query)) {
            while (rset.next()) {
                MiniBus miniBus = new MiniBus();
                miniBus.setNomMinibus(rset.getString("nominibus"));
                miniBus.setCapacite(rset.getInt("capacite"));
                listeMiniBus.add(miniBus);
                System.out.println(miniBus);
            }
        } catch (SQLException exc) {
            JOptionPane.showMessageDialog(null, "Erreur sql :" + exc.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            
        }
        return listeMiniBus;
    }
}
