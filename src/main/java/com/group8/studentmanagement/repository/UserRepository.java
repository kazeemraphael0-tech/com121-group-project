package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByUsername(String username);

    boolean existsByRoleIgnoreCase(String role);
}
