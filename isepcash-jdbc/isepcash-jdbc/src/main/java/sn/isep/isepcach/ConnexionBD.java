package sn.isep.isepcash;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnexionBD {
    private final String url;
    private final String utilisateur;
    private final String motDePasse;

    public ConnexionBD(String url, String utilisateur, String motDePasse) {
        this.url = url;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
    }

    public static ConnexionBD depuisFichier(String ressource) throws IOException {
        Properties props = new Properties();
        try (InputStream in = ConnexionBD.class.getClassLoader().getResourceAsStream(ressource)) {
            if (in == null) {
                throw new IOException("Fichier de configuration introuvable dans le classpath : " + ressource);
            }
            props.load(in);
        }

        String url = props.getProperty("db.url");
        String utilisateur = props.getProperty("db.user");
        String motDePasse = props.getProperty("db.password");

        if (url == null || utilisateur == null || motDePasse == null) {
            throw new IOException("Proprietes db.url, db.user ou db.password manquantes dans : " + ressource);
        }

        return new ConnexionBD(url, utilisateur, motDePasse);
    }

    public Connection ouvrir() throws SQLException {
        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }
}