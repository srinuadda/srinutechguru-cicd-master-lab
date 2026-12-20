package com.srinutechguru;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServletTest {

    private final GreetingServlet servlet = new GreetingServlet();

    @Test
    void testDefaultGreetingWhenNull() {
        assertEquals("Hello, SrinuTechGuru Learner!", servlet.buildGreeting(null));
    }

    @Test
    void testDefaultGreetingWhenBlank() {
        assertEquals("Hello, SrinuTechGuru Learner!", servlet.buildGreeting("   "));
    }

    @Test
    void testCustomGreeting() {
        assertEquals("Hello, Srinu!", servlet.buildGreeting("Srinu"));
    }

    @Test
    void testHtmlEscapingPreventsXss() {
        assertEquals("Hello, &lt;script&gt;alert(1)&lt;/script&gt;!",
                servlet.buildGreeting("<script>alert(1)</script>"));
    }
}
