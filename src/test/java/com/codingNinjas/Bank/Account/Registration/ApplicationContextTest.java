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
}
