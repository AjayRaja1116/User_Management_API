
package com.student.usermanagementapi.controller;

import com.student.usermanagementapi.model.User;
import com.student.usermanagementapi.service.UserService;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Add User
    @PostMapping
    public User addUser(@Valid @RequestBody User user) {
        return userService.addUser(user);
    }

    // Get All Users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get User By ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Update User
    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @Valid @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    // Pagination and Sorting
    @GetMapping("/page")
    public Page<User> getUsersPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction sortDirection =
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return userService.getUsersPage(pageable);
    }

    // Search by name
    @GetMapping("/search")
    public List<User> searchUsersByName(
            @RequestParam String name) {

        return userService.searchUsersByName(name);
    }

    // Search by email
    @GetMapping("/search/email")
    public User searchUserByEmail(
            @RequestParam String email) {

        return userService.searchUserByEmail(email);
    }

    // Filter users by age
    @GetMapping("/filter/age")
    public List<User> filterUsersByAge(
            @RequestParam int minAge,
            @RequestParam int maxAge) {

        return userService.filterUsersByAge(minAge, maxAge);
    }
}
