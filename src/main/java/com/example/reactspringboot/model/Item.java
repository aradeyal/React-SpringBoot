package com.example.reactspringboot.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Example entity used to demonstrate CRUD operations protected by JWT.
 */
@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;
}