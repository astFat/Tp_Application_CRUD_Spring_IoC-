package dao;

import entities.Client;
import singleton.SingletonConnection;
import java.sql.*;
import java.util.*;

public class DaoImpl implements IDao {
    
    @Override
    public void ajouter(Client c) {
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO client(nom, prenom, age) VALUES(?,?,?)"
            );
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<Client> getAll() {
        List<Client> list = new ArrayList<>();
        try {
            Connection conn = SingletonConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM client ORDER BY id");
            
            while(rs.next()) {
                Client c = new Client();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setAge(rs.getInt("age"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @Override
    public Client getById(int id) {
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM client WHERE id = ?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                Client c = new Client();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setAge(rs.getInt("age"));
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public void modifier(Client c) {
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE client SET nom=?, prenom=?, age=? WHERE id=?"
            );
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void supprimer(int id) {
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM client WHERE id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<Client> chercher(String motCle) {
        List<Client> list = new ArrayList<>();
        try {
            Connection conn = SingletonConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM clients WHERE nom LIKE ? OR prenom LIKE ?"
            );
            String pattern = "%" + motCle + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Client c = new Client();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setAge(rs.getInt("age"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}