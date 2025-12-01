import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestConnexion {
    public static void main(String[] args) {
        ConnexionBD connexionBD = new ConnexionBD("jdbc:postgresql://localhost:5432/testdb", "postgres", "jimmy2006");
        Connection connexion = connexionBD.getConnexion();
        if (connexion != null) {
            try {
                Statement statement = connexion.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM utilisateurs");
                while (resultSet.next()) {
                    System.out.println(resultSet.getInt("id") + " " + resultSet.getString("nom") + " " + resultSet.getString("prenom") + " " + resultSet.getString("email"));
                }
            } catch (SQLException e) {
                System.out.println("Erreur de requête : " + e.getMessage());
            } finally {
                try {
                    connexion.close();
                } catch (SQLException e) {
                    System.out.println("Erreur de fermeture de connexion : " + e.getMessage());
                }
            }
        }
    }
}