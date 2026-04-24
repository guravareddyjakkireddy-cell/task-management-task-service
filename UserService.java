package com.example.userservice.service;

import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) { this.repository = repository; }

    public List<User> getAllUsers() { return repository.findAll(); }
    public User getUserById(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id)); }
    public User createUser(User user) { return repository.save(user); }
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        return repository.save(existing);
    }
    public void deleteUser(Long id) { repository.deleteById(id); }
}
