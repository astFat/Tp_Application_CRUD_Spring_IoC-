package metier;

import dao.IDao;
import entities.Client;
import java.util.List;

public class MetierImpl implements IMetier {
	
    private IDao dao; 
    
    public void setDao(IDao dao) {
        this.dao = dao;
    }
    
    @Override
    public void ajouter(Client c) {
        if(c.getNom() == null || c.getNom().trim().isEmpty()) {
            throw new RuntimeException("Le nom est obligatoire");
        }
        if(c.getPrenom() == null || c.getPrenom().trim().isEmpty()) {
            throw new RuntimeException("Le prénom est obligatoire");
        }
        if(c.getAge() < 18) {
            throw new RuntimeException("Client mineur");
        }
        dao.ajouter(c);
    }
    
    @Override
    public List<Client> getAll() {
        return dao.getAll();
    }
    
    @Override
    public Client getById(int id) {
        return dao.getById(id);
    }
    
    @Override
    public void modifier(Client c) {
        if(c.getNom() == null || c.getNom().trim().isEmpty()) {
            throw new RuntimeException("Le nom est obligatoire");
        }
        if(c.getPrenom() == null || c.getPrenom().trim().isEmpty()) {
            throw new RuntimeException("Le prénom est obligatoire");
        }
        if(c.getAge() < 18) {
            throw new RuntimeException("Client mineur");
        }
        dao.modifier(c);
    }
    
    @Override
    public void supprimer(int id) {
        dao.supprimer(id);
    }
    
    @Override
    public List<Client> chercher(String motCle) {
        if(motCle == null || motCle.trim().isEmpty()) {
            return getAll();
        }
        return dao.chercher(motCle);
    }
}