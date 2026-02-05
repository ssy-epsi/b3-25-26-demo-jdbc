package fr.epsi.b32526;

import fr.epsi.b32526.bo.Personne;
import fr.epsi.b32526.dal.PersonneDAO;
import fr.epsi.b32526.dal.PersonneJdbcDAO;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {


    private static final Scanner SC = new Scanner(System.in);

    static void main() throws SQLException {

        System.out.println("Bienvenue dans notre super App...");
        System.out.println("Merci de vous identifier :");
        System.out.print("Login : ");
        String login = SC.nextLine();
        System.out.print("Mot de passe : ");
        String pwd = SC.nextLine();

        loginPasSecured(login, pwd);
        loginSecured(login, pwd);
    }

    static void loginPasSecured(String login, String motDePasse) {

        PersonneDAO dao = new PersonneJdbcDAO();
        try {
            Personne personne = dao.login(login, motDePasse);
            System.out.println("Bienvenue à toi " + personne.getPrenom());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    static void loginSecured(String login, String motDePasse) {

        PersonneDAO dao = new PersonneJdbcDAO();
        try {
            Personne personne = dao.securedLogin(login, motDePasse);
            System.out.println("Bienvenue à toi " + personne.getPrenom());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
