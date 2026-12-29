package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.User;
import java.util.List;

public interface UserRepository {

    List<User> findAll();
    User findById(int id);
    User findByUsername(String username);
    User findByEmail(String email);
    boolean save(User user);
    boolean update(User user);
    boolean deleteById(int id);
}
