package com.codingNinjas.Bank.Account.Registration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class ApplicationContextTest {

    @Test
    void loadsPrototypeAccountBeansAndUserBean() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml")) {
            User user = context.getBean("user", User.class);
            Account firstSavings = context.getBean("savingsAccount", Account.class);
            Account secondSavings = context.getBean("savingsAccount", Account.class);

            assertNotNull(user);
            assertNotNull(firstSavings);
            assertNotNull(secondSavings);
            assertTrue(firstSavings != secondSavings);
        }
    }

    @Test
    void printsLifecycleMessagesWhenBeansAreCreatedAndDestroyed() {
        String output = ConsoleTestSupport.captureOutput(() -> {
            try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml")) {
                context.getBean("currentAccount", Account.class);
                context.getBean("savingsAccount", Account.class);
            }
        });

        assertTrue(output.contains("User bean has been instantiated and I'm the init() method"));
        assertTrue(output.contains("Current Account has been created I'm the init() method"));
        assertTrue(output.contains("Savings Account has been created I'm the init() method"));
        assertTrue(output.contains("User bean has been closed and I'm the destroy() method"));
    }
}
