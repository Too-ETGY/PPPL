package com.example;

import java.util.ArrayList;
import java.util.List;

public class Wallet {

    private String owner;
    private List<String> cards;
    private int cash; // total uang rupiah

    // Constructor
    public Wallet() {
        this.cards = new ArrayList<>();
        this.cash = 0;
    }

    // Set owner
    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getOwner() {
        return owner;
    }

    // Add card
    public void addCard(String card) {
        cards.add(card);
    }

    // Remove card
    public void removeCard(String card) {
        if (!cards.contains(card)) {
            throw new IllegalArgumentException("Card not found");
        }
        cards.remove(card);
    }

    public List<String> getCards() {
        return cards;
    }

    // Deposit money
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        cash += amount;
    }

    // Withdraw money
    public void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > cash) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        cash -= amount;
    }

    public int getBalance() {
        return cash;
    }
}
