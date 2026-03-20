package com.codingNinjas.Bank.Account.Registration;

import java.util.Scanner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BankAccountRegistrationApplication {

    public static void main(String[] args) {
        try (
                ConfigurableApplicationContext context = new SpringApplicationBuilder(BankAccountRegistrationApplication.class)
                        .web(WebApplicationType.NONE)
                        .run(args);
                Scanner scanner = new Scanner(System.in)
        ) {
            new AccountRegistrationWorkflow(context, scanner).run();
        }
    }
}
