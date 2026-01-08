package com.example.demo.service;

import com.example.demo.repository.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());
        if (optionalUser.isPresent()) {
            throw new IllegalStateException("This email is already taken");
        }

        user.setAge(Period.between(user.getBirth(), LocalDate.now()).getYears());

        return userRepository.save(user);
    }

    public void deleteUser(UUID userId) {
        Optional<User> optionalUser = userRepository.findById(userId);

        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("The user doesn't exist");
        }

        userRepository.deleteById(userId);
    }

    public User updateUser(UUID userId, String newUserEmail, String newUserName) {
        Optional<User> optionalUser = userRepository.findById(userId);

        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("The user doesn't exist");
        }

        User user = optionalUser.get();

        if (newUserEmail != null && !newUserEmail.equals(user.getEmail())) {
            Optional<User> foundByEmail = userRepository.findByEmail(newUserEmail);
            if (foundByEmail.isPresent()) {
                throw new IllegalStateException("This email is already taken");
            }

            user.setEmail(newUserEmail);
        }

        if (newUserName != null && !newUserName.equals(user.getName())) {
            user.setName(newUserName);
        }

       userRepository.save(user);

        Optional<User> updatedUser = userRepository.findById(userId);
        if (updatedUser.isEmpty()) {
            throw new IllegalStateException("The user doesn't exist");
        }

        return updatedUser.get();
    }
}
