package com.example.reactspringboot.repository;

import com.example.reactspringboot.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for Item entities.
 */
public interface ItemRepository extends JpaRepository<Item, Long> {
    // default CRUD methods provided by JpaRepository
}