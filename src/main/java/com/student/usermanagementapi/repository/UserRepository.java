
package com.student.usermanagementapi.repository;

import com.student.usermanagementapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    // Check duplicate email
    boolean existsByEmail(String email);

    // Search users by name
    List<User> findByNameContainingIgnoreCase(String name);

    // Search user by email
    User findByEmailIgnoreCase(String email);

    // Filter users by age range
    List<User> findByAgeBetween(int minAge, int maxAge);
}
