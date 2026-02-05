package fr.epsi.b32526.dal;

import fr.epsi.b32526.bo.Personne;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PersonneJdbcDAO implements PersonneDAO {

    private static final String LOGIN_QUERY = "SELECT * FROM personne WHERE login = '%s' AND mdp = '%s'";
    private static final String SECURED_LOGIN_QUERY = "SELECT * FROM personne WHERE login = ? AND mdp = ?";


    @Override
    public Personne login(String login, String mdp) throws Exception {

        Connection connection = PersistenceManager.getConnexion();
        String finalQuery = String.format(LOGIN_QUERY, login, mdp);
        System.out.println(finalQuery);
        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(finalQuery);) {
            if (rs.next()) {
                return new Personne(
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("login"),
                        rs.getString("mdp")
                );
            }
        }
        throw new Exception("Personne non trouvée");
    }

    @Override
    public Personne securedLogin(String login, String mdp) throws Exception {
        Connection connection = PersistenceManager.getConnexion();
        try (PreparedStatement pst = connection.prepareStatement(SECURED_LOGIN_QUERY)) {
            pst.setString(1, login);
            pst.setString(2, mdp);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Personne(
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("login"),
                            rs.getString("mdp")
                    );
                }
            }
            throw new Exception("Personne non trouvée");
        }
    }
}
