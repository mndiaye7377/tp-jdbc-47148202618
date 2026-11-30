package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionBD {
    private static String url;
    private static String utilisateur;
    private static String motDePasse;
   
    public ConnexionBD(String url, String utilisateur, String motDePasse) {
        this.url = url;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
    }
    static ConnexionBD depuisFichier("db.properties") throws IOException{

    }

    public static Connection ouvrir() throws SQLException {
        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }

}
