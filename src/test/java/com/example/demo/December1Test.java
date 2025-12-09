package com.example.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

public class December1Test {

    @ParameterizedTest
    @CsvSource({
            "R, 10, 50, 60",
            "R, 60, 50, 10",
            "L, 20, 30, 10",
            "L, 40, 30, 90",
            "R, 0, 0, 0",
            "L, 0, 0, 0",
            "R, 100, 50, 50",
            "L, 100, 50, 50"
    })
    public void testInstruction(String letter, int digit, int start, int expected) {
        December1 december1 = new December1();
        int result = december1.instruction(letter, digit, start);
        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "R10, 50, 0",
            "R60, 40, 1",
            "L20, 30, 0",
            "L40, 40, 1",
            "R0, 0, 1",
            "L0, 0, 1",
            "R100, 50, 0",
            "L100, 50, 0"
    })
    public void testPassword(String instruction, int start, int expected) {
        December1 december1 = new December1();
        int result = december1.getPassword(List.of(instruction), start);
        Assertions.assertEquals(expected, result);
    }
}
