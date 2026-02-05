package fr.epsi.b32526.dal;

import fr.epsi.b32526.bo.Personne;

public interface PersonneDAO {

    Personne login(String login, String mdp) throws Exception;

    Personne securedLogin(String login, String mdp) throws Exception;
}
