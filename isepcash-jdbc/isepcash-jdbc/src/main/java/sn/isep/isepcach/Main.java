package sn.isep.isepcash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String sqlComptes = """
                CREATE TABLE IF NOT EXISTS comptes (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    numero_telephone VARCHAR(20) NOT NULL UNIQUE,
                    titulaire VARCHAR(100) NOT NULL,
                    solde DECIMAL(12,2) NOT NULL DEFAULT 0.00
                )
                """;

        String sqlTransactions = """
                CREATE TABLE IF NOT EXISTS transactions (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    compte_id INT NOT NULL,
                    type_operation VARCHAR(20) NOT NULL,
                    montant DECIMAL(12,2) NOT NULL,
                    date_operation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    CONSTRAINT fk_transactions_compte
                        FOREIGN KEY (compte_id) REFERENCES comptes(id)
                )
                """;

        try {
            ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
            try (Connection cx = bd.ouvrir();
                 Statement st = cx.createStatement()) {
                st.executeUpdate(sqlComptes);
                st.executeUpdate(sqlTransactions);
                System.out.println("Tables comptes et transactions creees avec succes !");
            }
        } catch (IOException | SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}