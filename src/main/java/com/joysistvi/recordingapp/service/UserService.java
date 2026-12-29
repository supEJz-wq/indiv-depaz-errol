package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.User;
import java.util.List;

public interface UserService {

    User login(String username, String password);
    boolean registerUser(String username, String password, String email);
    boolean createUser(String username, String password, String email, String role);
    List<User> getAllUsers();
    User getUserById(int id);
    boolean updateUser(int id, String username, String email, String role);
    boolean deleteUser(int id);
}
