package com.example.Kopilka.repository;

import com.example.Kopilka.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Этот метод позволит искать пользователя по имени и фамилии одновременно
    Optional<User> findByNameAndSurname(String name, String surname);
}