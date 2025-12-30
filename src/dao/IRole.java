package dao;

import entities.Role;

public interface IRole extends Repository<Role>{
    Role findById(String name);
}
