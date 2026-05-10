package sanos.salvos.user_service.service;

import sanos.salvos.user_service.model.User;
import sanos.salvos.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User createUser(User user) {
        return repository.save(user);
    }

    public User getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }

    public User update(Long id, User newData) {
        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(newData.getName());
        user.setEmail(newData.getEmail());
        user.setPassword(newData.getPassword());
        user.setRole(newData.getRole());

        return repository.save(user);
    }
}