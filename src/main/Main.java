package main;

import dao.IRole;
import dao.impl.RoleImpl;
import entities.Role;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        IRole roleDao = new RoleImpl();
        /*Role role = new Role();
        role.setName("ETUDIANT");
        role.setDescription("Role Etudiant");
        int ok = roleDao.add(role);
        if (ok == 1)
            System.out.println("Role crée avec succés");
        else
            System.out.println("Echec d'insertion");*/

        List<Role> roles = roleDao.getAll();
        for (Role role : roles) {
            System.out.println(role);
        }
    }
}