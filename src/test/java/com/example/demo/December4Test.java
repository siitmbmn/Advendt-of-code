package com.example.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;
import java.util.List;

public class December4Test {
    List<String> parts = Arrays.asList(
            "..@@.@@@@.",
            "@@@.@.@.@@",
            "@@@@@.@.@@",
            "@.@@@@..@.",
            "@@.@@@@.@@",
            ".@@@@@@@.@",
            ".@.@.@.@@@",
            "@.@@@.@@@@",
            ".@@@@@@@@.",
            "@.@.@@@.@."
    );

    @Test
    public void testCountPaperRolls() {
        int count = December4.movablePaperRolls(December4.makeMatrix(parts));
        Assertions.assertEquals(13, count);
    }

    @ParameterizedTest
    @CsvSource({
            "0,2,1",
            "0,3,1",
            "0,7,0"
    })
    public void testIsMovable(int row, int col, int expected) {
        List<List<String>> matrix = December4.makeMatrix(parts);
        Assertions.assertEquals(expected, December4.isMovable(matrix, row, col));
    }

}
