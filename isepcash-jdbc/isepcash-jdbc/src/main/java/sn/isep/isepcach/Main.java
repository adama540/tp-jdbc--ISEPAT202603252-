package sn.isep.isepcash;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
            GestionComptes gc = new GestionComptes(bd);
            gc.creerTable();
            for (String col : gc.colonnes()) {
                System.out.println(col);
            }
        } catch (IOException | SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}