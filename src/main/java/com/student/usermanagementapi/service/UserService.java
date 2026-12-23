
package com.student.usermanagementapi.service;

import com.student.usermanagementapi.model.User;
import com.student.usermanagementapi.repository.UserRepository;
import com.student.usermanagementapi.exception.UserNotFoundException;
import com.student.usermanagementapi.exception.DuplicateEmailException;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Check duplicate email
    private void checkEmailExists(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException(
                "Email already exists: " + email
            );
        }
    }

    // Add User
    public User addUser(User user) {
        checkEmailExists(user.getEmail());
        return userRepository.save(user);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get User By ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() ->
                new UserNotFoundException(
                    "User not found with ID: " + id
                )
            );
    }

    // Update User
    public User updateUser(Long id, User updatedUser) {

        User existingUser = userRepository.findById(id)
            .orElseThrow(() ->
                new UserNotFoundException(
                    "User not found with ID: " + id
                )
            );

        if (!existingUser.getEmail().equals(updatedUser.getEmail())) {
            checkEmailExists(updatedUser.getEmail());
        }

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setAge(updatedUser.getAge());

        return userRepository.save(existingUser);
    }

    // Delete User
    public String deleteUser(Long id) {

        User user = userRepository.findById(id)
            .orElseThrow(() ->
                new UserNotFoundException(
                    "User not found with ID: " + id
                )
            );

        userRepository.delete(user);

        return "User deleted successfully with ID: " + id;
    }

    // Pagination and Sorting
    public Page<User> getUsersPage(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    // Search by name
    public List<User> searchUsersByName(String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    // Search by email
    public User searchUserByEmail(String email) {

        User user = userRepository.findByEmailIgnoreCase(email);

        if (user == null) {
            throw new UserNotFoundException(
                "User not found with email: " + email
            );
        }

        return user;
    }

    // Filter users by age
    public List<User> filterUsersByAge(int minAge, int maxAge) {

        if (minAge < 0 || maxAge < minAge) {
            throw new IllegalArgumentException(
                "Invalid age range"
            );
        }

        return userRepository.findByAgeBetween(minAge, maxAge);
    }
}
