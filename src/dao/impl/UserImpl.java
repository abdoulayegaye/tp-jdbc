package dao.impl;

import config.DB;
import dao.IRole;
import dao.IUser;
import entities.Role;
import entities.User;
import tools.Utils;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserImpl implements IUser {

    private DB db = new DB();
    private int ok;
    private ResultSet rs;
    private IRole iRole = new RoleImpl();

    @Override
    public List<User> getUsersByRole(String role) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users u, roles r WHERE u.role = r.id AND r.name LIKE ? ORDER BY lastname ASC";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, "%"+role+"%");
            rs = db.executeSelect();
            while (rs.next()){
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setFirstname(rs.getString("firstname"));
                user.setLastname(rs.getString("lastname"));
                user.setRole(iRole.getById(rs.getInt("role")));
                users.add(user);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    @Override
    public int add(User user) {
        String sql = "INSERT INTO users(id, username, password, firstname, lastname, role) VALUES(NULL,?,?,?,?,?)";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, user.getUsername());
            String passwordHashed = Utils.hashPassword(user.getPassword());
            db.getPstm().setString(2, passwordHashed);
            db.getPstm().setString(3, user.getFirstname());
            db.getPstm().setString(4, user.getLastname());
            db.getPstm().setInt(5, user.getRole().getId());
            ok = db.executeMaj();
            db.closeConnection();
        }catch(Exception e){
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public List<User> getAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY lastname ASC";
        try{
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()){
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setFirstname(rs.getString("firstname"));
                user.setLastname(rs.getString("lastname"));
                int idRole = rs.getInt("role");
                Role role = iRole.getById(idRole);
                user.setRole(role);
                users.add(user);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    @Override
    public User getById(int id) {
        User user = null;
        String sql = "SELECT * FROM users WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()){
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setFirstname(rs.getString("firstname"));
                user.setLastname(rs.getString("lastname"));
                int idRole = rs.getInt("role");
                Role role = iRole.getById(idRole);
                user.setRole(role);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public int update(User user) {
        String sql = "UPDATE users SET firstname = ?, lastname = ?, role = ? WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, user.getFirstname());
            db.getPstm().setString(2, user.getLastname());
            db.getPstm().setInt(3, user.getRole().getId());
            db.getPstm().setInt(4, user.getId());
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }
}
