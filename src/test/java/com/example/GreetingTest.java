package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingTest {
    @Test
    void testHelloBasic() {
        Greeting greeting = new Greeting();
        String result = greeting.sayHello("World");
        assertEquals("Hello, World", result);
    }

    @Test
    void testHelloNull() {
        // This test will fail because the null case is not handled yet.
        Greeting greeting = new Greeting();
        String result = greeting.sayHello(null);
        assertEquals("Hello, Friend", result);
    }
}
