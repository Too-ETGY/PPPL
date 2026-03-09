package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class WalletTest {

    private Wallet wallet;

    @BeforeEach
    void setup() {
        wallet = new Wallet();
    }

    @Test
    void testConstructor() {
        assertNotNull(wallet);
        assertEquals(0, wallet.getBalance());
        assertTrue(wallet.getCards().isEmpty());
    }

    @Test
    void testSetOwner() {
        wallet.setOwner("smn");
        assertEquals("smn", wallet.getOwner());
    }

    @Test
    void testDeposit() {
        wallet.deposit(100000);
        assertEquals(100000, wallet.getBalance());
    }

    @Test
    void testWithdraw() {
        wallet.deposit(100000);
        wallet.withdraw(40000);
        assertEquals(60000, wallet.getBalance());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        wallet.deposit(50000);

        assertThrows(IllegalArgumentException.class, () -> {
            wallet.withdraw(100000);
        });
    }

    @Test
    void testAddCard() {
        wallet.addCard("Debit BCA");
        assertEquals(1, wallet.getCards().size());
        assertTrue(wallet.getCards().contains("Debit BCA"));
    }

    @Test
    void testRemoveCard() {
        wallet.addCard("Debit BCA");
        wallet.removeCard("Debit BCA");
        assertFalse(wallet.getCards().contains("Debit BCA"));
    }

    @Test
    void testRemoveNonExistingCard() {
        assertThrows(IllegalArgumentException.class, () -> {
            wallet.removeCard("Visa");
        });
    }

    @Test
    void testDepositNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            wallet.deposit(-1000);
        });
    }


    @ParameterizedTest
    @ValueSource(ints = {1, -1})
    void testCash(){
        pass;
    }



    
}
