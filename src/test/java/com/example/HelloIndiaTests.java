package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HelloIndiaTests {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void printsHelloIndiaWithEmptyArgs() {
        HelloIndia.main(new String[0]);
        assertEquals("Hello India" + System.lineSeparator(), outContent.toString());
    }

    @Test
    void printsHelloIndiaWithSomeArgs() {
        HelloIndia.main(new String[]{"arg1", "arg2"});
        assertEquals("Hello India" + System.lineSeparator(), outContent.toString());
    }

    @Test
    void printsHelloIndiaWithNullArgs() {
        try {
            HelloIndia.main(null);
            assertEquals("Hello India" + System.lineSeparator(), outContent.toString());
        } catch (Exception e) {
            fail("main method should not throw an exception when given null args");
        }
    }
}