package com.codingNinjas.Bank.Account.Registration;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

class AccountRegistrationWorkflowTest {

    @Test
    void registersCurrentAndSavingsAccounts() {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(BankAccountRegistrationApplication.class)
                .web(WebApplicationType.NONE)
                .run()) {
            AccountRegistrationWorkflow workflow = new AccountRegistrationWorkflow(
                    context,
                    scannerFor("Bipin", "1", "1", "5000", "1", "1", "2", "2000", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Welcome to Account Registration Application!"));
            assertTrue(output.contains("Current Account has been created I'm the init() method"));
            assertTrue(output.contains("Savings Account has been created I'm the init() method"));
            assertTrue(output.contains("Hi Bipin, here is the list of your accounts:"));
            assertTrue(output.contains("Current Account with opening balance: 5000.0"));
            assertTrue(output.contains("Savings Account with opening balance: 2000.0"));
        }
    }

    @Test
    void retriesInvalidBalanceBeforeAddingAccount() {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(BankAccountRegistrationApplication.class)
                .web(WebApplicationType.NONE)
                .run()) {
            AccountRegistrationWorkflow workflow = new AccountRegistrationWorkflow(
                    context,
                    scannerFor("Anaya", "1", "2", "-10", "1500", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Please enter a valid positive balance."));
            assertTrue(output.contains("Savings Account with opening balance: 1500.0"));
        }
    }

    @Test
    void retriesBlankNameBeforeContinuing() {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(BankAccountRegistrationApplication.class)
                .web(WebApplicationType.NONE)
                .run()) {
            AccountRegistrationWorkflow workflow = new AccountRegistrationWorkflow(
                    context,
                    scannerFor("", "Bipin", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Value cannot be blank. Please try again."));
            assertTrue(output.contains("Hi Bipin, here is the list of your accounts:"));
        }
    }

    private Scanner scannerFor(String... lines) {
        String input = String.join(System.lineSeparator(), lines) + System.lineSeparator();
        return new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }
}
