package com.example.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

public class December3Test {

    @ParameterizedTest
    @CsvSource({
            "987654321111111, 98",
            "811111111111119, 89",
            "234234234234278, 78",
            "818181911112111, 92"
    })
    public void testGetJolt(String input, int expected) {
        String[] parts = input.split("");
        int result = December3.getJolts(Arrays.asList(parts));
        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "987654321111111, 98",
            "811111111111119, 89",
            "234234234234278, 78",
            "818181911112111, 92"
    })
    public void testGetJolt2(String input, long expected) {
        String[] parts = input.split("");
        long result = December3.getJolts(Arrays.asList(parts), 2);
        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "987654321111111, 987654321111",
            "811111111111119, 811111111119",
            "234234234234278, 434234234278",
            "818181911112111, 888911112111"
    })
    public void testGetJolt12(String input, long expected) {
        String[] parts = input.split("");
        long result = December3.getJolts(Arrays.asList(parts), 12);
        Assertions.assertEquals(expected, result);
    }
}
