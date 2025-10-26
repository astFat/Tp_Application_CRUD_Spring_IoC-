package metier;

import entities.Client;
import java.util.List;

public interface IMetier {
    void ajouter(Client c);
    List<Client> getAll();
    Client getById(int id);
    void modifier(Client c);
    void supprimer(int id);
    List<Client> chercher(String motCle);
}