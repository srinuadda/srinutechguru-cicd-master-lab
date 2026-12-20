package com.srinutechguru;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GreetingServletTest {
    @Test
    void testDefaultGreeting() {
        GreetingServlet servlet = new GreetingServlet();
        assertEquals("Hello, SrinuTechGuru Learner!", servlet.buildGreeting(null));
    }

    @Test
    void testCustomGreeting() {
        GreetingServlet servlet = new GreetingServlet();
        assertEquals("Hello, Srinu!", servlet.buildGreeting("Srinu"));
    }
}
