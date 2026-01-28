package com.challenge;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class test_bank {

    @Test
    void depositShouldIncreaseBalance() {
        BankAccount acc = new BankAccount();
        acc.deposit(100);
        assertEquals(100, acc.getBalance());
    }

    @Test
    void withdrawingMoreThanBalanceShouldThrowError() {
        BankAccount account = new BankAccount();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(50)
        );

        assertEquals("Insufficient funds", exception.getMessage());
    }

    @Test
    void zeroInitialBalance() {
        BankAccount account = new BankAccount();
        assertEquals(0, account.getBalance());
    }
}
