package dao.impl;

import config.DB;
import dao.IRole;
import entities.Role;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RoleImpl implements IRole {

    private DB db = new DB();
    private int ok;
    private ResultSet rs;

    @Override
    public int add(Role role) {
        //Ecriture de la requete SQL
        String sql = "INSERT INTO roles (id,name,description) VALUES (NULL,?,?)";
        try {
            //Ouverture de la connexion et Préparation de la requete SQL
            db.initPrepar(sql);
            //Passage de valeurs
            db.getPstm().setString(1, role.getName());
            db.getPstm().setString(2, role.getDescription());
            //Exécution de la requete
            ok = db.executeMaj();
            //Fermeture de la connexion
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public List<Role> getAll() {
        List<Role> roles = new ArrayList<>();
        String sql = "SELECT * FROM roles ORDER BY name ASC";
        try{
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()){
                Role role = new Role();
                role.setId(rs.getInt(1));
                role.setName(rs.getString("name"));
                role.setDescription(rs.getString(3));
                roles.add(role);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return roles;
    }

    @Override
    public Role getById(int id) {
        Role role = null;
        String sql = "SELECT * FROM roles WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()){
                role = new Role();
                role.setId(rs.getInt(1));
                role.setName(rs.getString("name"));
                role.setDescription(rs.getString(3));
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return role;
    }

    @Override
    public int update(Role role) {
        String sql = "UPDATE roles SET name = ?, description = ? WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, role.getName());
            db.getPstm().setString(2, role.getDescription());
            db.getPstm().setInt(3, role.getId());
            ok = db.executeMaj();
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM roles WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            ok = db.executeMaj();
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public Role findById(String name) {
        Role role = null;
        String sql = "SELECT * FROM roles WHERE name LIKE ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, "%"+name+"%");
            rs = db.executeSelect();
            if (rs.next()){
                role = new Role();
                role.setId(rs.getInt("id"));
                role.setName(rs.getString("name"));
                role.setDescription(rs.getString("description"));
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return role;
    }
}
