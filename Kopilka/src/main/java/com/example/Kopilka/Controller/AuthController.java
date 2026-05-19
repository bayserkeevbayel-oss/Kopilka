package com.example.Kopilka.Controller;

import com.example.Kopilka.model.User;
import com.example.Kopilka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> request) {
        String name = request.get("name");
        String surname = request.get("surname");
        String password = request.get("password");

        // 1. Проверка на пустые поля
        if (name == null || name.trim().isEmpty() ||
                surname == null || surname.trim().isEmpty() ||
                password == null || password.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Все поля должны быть заполнены!"));
        }

        // 2. Проверка, существует ли уже пользователь с таким же Именем и Фамилией
        if (userRepository.findByNameAndSurname(name.trim(), surname.trim()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Пользователь с такими именем и фамилией уже зарегистрирован!"));
        }

        // 3. Создание и сохранение нового пользователя
        User newUser = new User();
        newUser.setName(name.trim());
        newUser.setSurname(surname.trim());
        newUser.setPassword(password); // В будущем сюда стоит добавить шифрование BCrypt

        userRepository.save(newUser);

        return ResponseEntity.ok(Map.of("message", "Регистрация завершена успешно!"));
    }
}