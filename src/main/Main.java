package main;

import dao.IRole;
import dao.IUser;
import dao.impl.RoleImpl;
import dao.impl.UserImpl;
import entities.Role;
import entities.User;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        IUser iUser = new UserImpl();
        IRole iRole = new RoleImpl();
        /*User user = new User();
        user.setUsername("user1");
        user.setPassword("passer");
        user.setFirstname("user1");
        user.setLastname("user1");
        user.setRole(new Role());
        int ok = iUser.add(user);
        if(ok == 1){
            System.out.println("insertion ok");
        }*/
        String nameRole = "user";
        Role roleSearch = iRole.findById(nameRole);
        if(roleSearch == null){
            System.out.println("Role introuvable dans la BD");
        }else {
            for (User u : iUser.getUsersByRole(nameRole)) {
                System.out.println(u);
            }
        }
    }
}