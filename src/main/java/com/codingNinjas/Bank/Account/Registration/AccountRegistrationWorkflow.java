package com.codingNinjas.Bank.Account.Registration;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;

public class AccountRegistrationWorkflow {

    private final ApplicationContext context;
    private final Scanner scanner;

    public AccountRegistrationWorkflow(ApplicationContext context, Scanner scanner) {
        this.context = context;
        this.scanner = scanner;
    }

    public void run() {
        User user = context.getBean("user", User.class);

        System.out.println("Welcome to Account Registration Application!");
        user.setUserDetails(promptForNonBlank("Please enter your name:"));

        while (true) {
            Integer choice = promptForMenuChoice(
                    "Do you want to add account",
                    "1. Yes",
                    "2. No"
            );

            if (choice == 2) {
                break;
            }

            Account account = getAccountFromChoice();
            account.addBalance(promptForPositiveDouble("Enter the opening balance"));
            user.addAccount(account);

            Integer addMore = promptForMenuChoice(
                    "Do you want to add more accounts",
                    "1. Yes",
                    "2. No"
            );

            if (addMore == 2) {
                break;
            }
        }

        printSummary(user);
    }

    private Account getAccountFromChoice() {
        Integer accountTypeChoice = promptForMenuChoice(
                "Please select the account type",
                "1. Current",
                "2. Savings"
        );

        return switch (accountTypeChoice) {
            case 1 -> context.getBean("currentAccount", Account.class);
            case 2 -> context.getBean("savingsAccount", Account.class);
            default -> throw new IllegalArgumentException("Unsupported account type choice: " + accountTypeChoice);
        };
    }

    private void printSummary(User user) {
        System.out.println("Hi " + user.getName() + ", here is the list of your accounts:");
        for (Account account : user.getAllAccounts()) {
            System.out.println(account.getAccountType() + " with opening balance: "
                    + account.getBalance() + " Reference Id: @" + Integer.toHexString(account.hashCode()));
        }
    }

    private Integer promptForMenuChoice(String prompt, String... options) {
        while (true) {
            System.out.println(prompt);
            for (String option : options) {
                System.out.println(option);
            }

            Integer value = parseInteger(readLine());
            if (value != null && value >= 1 && value <= options.length) {
                return value;
            }

            System.out.println("Invalid choice.");
        }
    }

    private String promptForNonBlank(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = readLine();
            if (value != null && !value.isBlank()) {
                return value;
            }

            System.out.println("Value cannot be blank. Please try again.");
        }
    }

    private double promptForPositiveDouble(String prompt) {
        while (true) {
            System.out.println(prompt);
            Double value = parseDouble(readLine());
            if (value != null && value > 0) {
                return value;
            }

            System.out.println("Please enter a valid positive balance.");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            return null;
        }

        return scanner.nextLine().trim();
    }

    private Integer parseInteger(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private Double parseDouble(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
