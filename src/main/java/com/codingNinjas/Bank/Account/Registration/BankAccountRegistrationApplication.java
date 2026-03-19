package com.codingNinjas.Bank.Account.Registration;

import java.util.Scanner;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BankAccountRegistrationApplication {

    public static void main(String[] args) {
        try (
                ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
                Scanner scanner = new Scanner(System.in)
        ) {
            new AccountRegistrationWorkflow(context, scanner).run();
        }
    }
}
