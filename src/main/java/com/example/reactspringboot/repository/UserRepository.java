package com.example.reactspringboot.repository;

import com.example.reactspringboot.model.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository for User entities.
 */
public interface UserRepository extends JpaRepository<User, Long> {
    /**
     * Load a user by username including roles to prevent LazyInitialization exceptions outside a transaction.
     *
     * @param username the username to search for
     * @return an optional user
     */
    @EntityGraph(attributePaths = "roles")
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}