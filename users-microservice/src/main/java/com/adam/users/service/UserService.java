package com.adam.users.service;

import com.adam.users.entities.Role;
import com.adam.users.entities.User;


public interface UserService {
User saveUser(User user);
User findUserByUsername (String username);
Role addRole(Role role);
User addRoleToUser(String username, String rolename);
}