package com.codingNinjas.Bank.Account.Registration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AccountTest {

    @ParameterizedTest
    @MethodSource("accountCases")
    void accumulatesBalanceAndReturnsAccountType(Account account, String expectedType) {
        account.addBalance(1000);
        account.addBalance(500);

        assertEquals(expectedType, account.getAccountType());
        assertEquals(1500, account.getBalance());
    }

    private static Stream<Arguments> accountCases() {
        return Stream.of(
                Arguments.of(new currentAccount(), "Current Account"),
                Arguments.of(new savingsAccount(), "Savings Account")
        );
    }
}
