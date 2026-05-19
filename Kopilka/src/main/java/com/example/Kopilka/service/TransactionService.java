package com.example.Kopilka.service;

import com.example.Kopilka.model.Transaction;
import com.example.Kopilka.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    // Сохранение новой транзакции
    @Transactional
    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Получение истории по ID пользователя
    public List<Transaction> getTransactionsByUserId(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    // Удаление транзакции
    @Transactional
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    // Подсчет текущего баланса
    public BigDecimal calculateBalance(Long userId) {
        List<Transaction> transactions = transactionRepository.findByUserId(userId);
        BigDecimal balance = BigDecimal.ZERO;

        for (Transaction t : transactions) {
            if ("income".equalsIgnoreCase(t.getType())) {
                balance = balance.add(t.getAmount());
            } else if ("expense".equalsIgnoreCase(t.getType())) {
                balance = balance.subtract(t.getAmount());
            }
        }
        return balance;
    }
}