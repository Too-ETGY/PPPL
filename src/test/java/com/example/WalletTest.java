package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class WalletTest {

    private Wallet wallet;

    @BeforeAll
    void initClass() {
        System.out.println("Starting Wallet Test Class");
    }

    @BeforeEach
    void setup() {
        wallet = new Wallet();
        // System.out.println("New wallet created for test");
    }

    @AfterEach
    void cleanMethod() {
        wallet = null;
        // System.out.println("Wallet cleaned after test");
    }

    @AfterAll
    void cleanClass() {
        System.out.println("All Wallet tests finished");
    }

    @Test
    @Order(1)
    void testConstructor() {
        assertNotNull(wallet);
        assertEquals(0, wallet.getBalance());
        assertTrue(wallet.getCards().isEmpty());
    }

    // @Test
    // @Order(2)
    // void testSetOwner() {
    //     // wallet.setOwner("smn");
    //     assertEquals("smn", wallet.getOwner());
    // }

    @Test
    @Order(3)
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
    @ValueSource(ints = {1000, 5000, 10000, 50000})
    void testDepositValid(int amount) {
        wallet.deposit(amount);
        assertEquals(amount, wallet.getBalance());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1000, -5000, -10000})
    void testDepositInvalid(int amount) {
        assertThrows(IllegalArgumentException.class, () -> {
            wallet.deposit(amount);
        });
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/withdraw-valid.csv", numLinesToSkip = 1)
    void testWithdrawValid(int deposit, int withdraw, int expectedTotal) {
        wallet.deposit(deposit);
        wallet.withdraw(withdraw);

        assertEquals(expectedTotal, wallet.getBalance());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/withdraw-invalid.csv", numLinesToSkip = 1)
    void testWithdrawInvalid(int deposit, int withdraw, String exceptionType) {

        // handle deposit dulu
        if (deposit < 0) {
            assertThrows(IllegalArgumentException.class, () -> {
                wallet.deposit(deposit);
            });
            return;
        }

        wallet.deposit(deposit);

        if (exceptionType.equals("IllegalArgumentException")) {
            assertThrows(IllegalArgumentException.class, () -> {
                wallet.withdraw(withdraw);
            });
        }

        if (exceptionType.equals("InsufficientFundsException")) {
            assertThrows(RuntimeException.class, () -> {
                wallet.withdraw(withdraw);
            });
        }
    }

    static Stream<Owner> ownerProvider() {
        return Stream.of(
            new Owner("1", "Tegar", "tegar@email.com"),
            new Owner("2", "Sinta", "sinta@email.com"),
            new Owner("3", "Budi", "budi@email.com")
        );
    }
    @ParameterizedTest
    @MethodSource("ownerProvider")
    void testSetOwnerObject(Owner owner) {

        wallet.setOwner(owner);

        assertEquals(owner, wallet.getOwner());
    }

}