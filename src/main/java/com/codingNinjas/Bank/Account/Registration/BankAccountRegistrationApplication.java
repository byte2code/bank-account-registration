package com.codingNinjas.Bank.Account.Registration;

import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BankAccountRegistrationApplication {

    public static void main(String[] args) {
        try (
                AnnotationConfigApplicationContext context =
                        new AnnotationConfigApplicationContext("com.codingNinjas.Bank.Account.Registration");
                Scanner scanner = new Scanner(System.in)
        ) {
            new AccountRegistrationWorkflow(context, scanner).run();
        }
    }
}
