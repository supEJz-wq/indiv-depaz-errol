package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.repository.UserRepository;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Validation Error: Username cannot be blank.");
            return null;
        }
        if (password == null || password.isEmpty()) {
            System.out.println("Validation Error: Password cannot be blank.");
            return null;
        }

        User user = userRepository.findByUsername(username.trim());
        if (user == null || !passwordMatches(password, user.getPassword())) {
            System.out.println("Login failed: invalid username or password.");
            return null;
        }
        return user;
    }

    @Override
    public boolean registerUser(String username, String password, String email) {
        return createAccount(username, password, email, "USER");
    }

    @Override
    public boolean createUser(String username, String password, String email, String role) {
        if (role == null || role.trim().isEmpty()) {
            role = "USER";
        }
        String normalizedRole = role.trim().toUpperCase();
        if (!normalizedRole.equals("ADMIN") && !normalizedRole.equals("USER")) {
            System.out.println("Validation Error: Role must be ADMIN or USER.");
            return false;
        }
        return createAccount(username, password, email, normalizedRole);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return null;
        }
        return userRepository.findById(id);
    }

    @Override
    public boolean updateUser(int id, String username, String email, String role) {
        if (id <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Validation Error: Username cannot be blank.");
            return false;
        }
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Validation Error: Email cannot be blank.");
            return false;
        }
        if (role == null || role.trim().isEmpty()) {
            System.out.println("Validation Error: Role cannot be blank.");
            return false;
        }
        String normalizedRole = role.trim().toUpperCase();
        if (!normalizedRole.equals("ADMIN") && !normalizedRole.equals("USER")) {
            System.out.println("Validation Error: Role must be ADMIN or USER.");
            return false;
        }
        User sameUsername = userRepository.findByUsername(username.trim());
        if (sameUsername != null && sameUsername.getId() != id) {
            System.out.println("Validation Error: Username already exists.");
            return false;
        }
        User sameEmail = userRepository.findByEmail(email.trim());
        if (sameEmail != null && sameEmail.getId() != id) {
            System.out.println("Validation Error: Email already exists.");
            return false;
        }
        User updated = new User(id, username.trim(), null, email.trim(), normalizedRole);
        return userRepository.update(updated);
    }

    @Override
    public boolean deleteUser(int id) {
        if (id <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        return userRepository.deleteById(id);
    }

    private boolean createAccount(String username, String password, String email, String role) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Validation Error: Username cannot be blank.");
            return false;
        }
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Validation Error: Email cannot be blank.");
            return false;
        }
        if (password == null || password.length() < 8) {
            System.out.println("Validation Error: Password must be at least 8 characters.");
            return false;
        }
        if (userRepository.findByUsername(username.trim()) != null) {
            System.out.println("Validation Error: Username already exists.");
            return false;
        }
        if (userRepository.findByEmail(email.trim()) != null) {
            System.out.println("Validation Error: Email already exists.");
            return false;
        }
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = new User(username.trim(), hashed, email.trim(), role);
        return userRepository.save(user);
    }

    private boolean passwordMatches(String plainPassword, String storedPassword) {
        if (plainPassword == null || storedPassword == null) {
            return false;
        }
        try {
            // jBCrypt 0.4 only accepts the $2a$ revision; seeded $2b$ hashes
            // verify identically once normalized for passwords under 72 bytes.
            String normalized = storedPassword.startsWith("$2b$")
                    ? "$2a$" + storedPassword.substring(4)
                    : storedPassword;
            if (normalized.startsWith("$2")) {
                return BCrypt.checkpw(plainPassword, normalized);
            }
            return plainPassword.equals(storedPassword);
        } catch (Exception e) {
            return false;
        }
    }
}
