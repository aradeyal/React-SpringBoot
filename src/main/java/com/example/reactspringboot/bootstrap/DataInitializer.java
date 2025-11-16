package com.example.reactspringboot.bootstrap;

import com.example.reactspringboot.model.Item;
import com.example.reactspringboot.model.Role;
import com.example.reactspringboot.model.User;
import com.example.reactspringboot.repository.ItemRepository;
import com.example.reactspringboot.repository.RoleRepository;
import com.example.reactspringboot.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Creates initial roles, users and sample data for non‑production profiles.  The admin user has both
 * ADMIN and USER roles, while the standard user has only the USER role.
 */
@Configuration
@Profile("!prod")
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final ItemRepository itemRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           ItemRepository itemRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.itemRepository = itemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = ensureRole("ADMIN", "Administrator role");
        Role userRole = ensureRole("USER", "Standard user role");

        // create admin user if not exists
        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .enabled(true)
                    .roles(toSet(adminRole, userRole))
                    .build();
            userRepository.save(admin);
        }

        // create normal user if not exists
        if (!userRepository.existsByUsername("user")) {
            User user = User.builder()
                    .username("user")
                    .password(passwordEncoder.encode("user123"))
                    .enabled(true)
                    .roles(toSet(userRole))
                    .build();
            userRepository.save(user);
        }

        // create some sample items for demonstration
        if (itemRepository.count() == 0) {
            itemRepository.saveAll(Arrays.asList(
                    Item.builder().name("Item A").description("First sample item").build(),
                    Item.builder().name("Item B").description("Second sample item").build(),
                    Item.builder().name("Item C").description("Third sample item").build()
            ));
        }
    }

    private Role ensureRole(String name, String description) {
        return roleRepository.findByName(name).orElseGet(() -> {
            Role role = Role.builder().name(name).description(description).build();
            return roleRepository.save(role);
        });
    }

    @SafeVarargs
    private final <T> Set<T> toSet(T... items) {
        return new HashSet<>(Arrays.asList(items));
    }
}