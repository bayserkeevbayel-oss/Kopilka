package com.example.Kopilka.Controller;

import com.example.Kopilka.model.Transaction;
import com.example.Kopilka.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*") // Чтобы браузер не блокировал запросы с фронтенда
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // 1. Получить всю историю транзакций для пользователя (пока хардкодим ID = 1)
    @GetMapping
    public List<com.example.Kopilka.model.Transaction> getAllTransactions() {
        return transactionService.getTransactionsByUserId(1L);
    }

    // 2. Получить текущий баланс для отображения в круге
    @GetMapping("/balance")
    public BigDecimal getBalance() {
        return transactionService.calculateBalance(1L);
    }

    // 3. Добавить новую транзакцию (когда нажали "+ ДОБАВИТЬ")
    @PostMapping
    public com.example.Kopilka.model.Transaction addTransaction(@RequestBody com.example.Kopilka.model.Transaction transaction) {
        transaction.setUserId(1L); // Временно привязываем к первому пользователю
        return transactionService.saveTransaction(transaction);
    }
    // Добавь этот метод внутрь класса TransactionController:
    // Метод для удаления транзакции по ID
    // Метод для удаления транзакции по ID
    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        // Мы вызываем метод СЕРВИСА, а не репозитория!
        transactionService.deleteTransaction(id);
    }

}