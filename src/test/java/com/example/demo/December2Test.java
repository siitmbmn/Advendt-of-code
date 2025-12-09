package com.example.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

public class December2Test {

    @ParameterizedTest
    @CsvSource({
            "11, 22 , 33",
            "95, 115, 99",
            "998, 1012, 1010",
            "1188511880, 1188511890, 1188511885",
            "222220, 222224, 222222",
            "1698522, 1698528, 0",
            "446443, 446449, 446446",
            "38593856, 38593862, 38593859"
    })
    public void testAnalysisRange(long min, long max, long expected) {
        long result = December2.analyseRange(min, max);
        Assertions.assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "11, 22 , 33",
            "95, 115, 210",
            "998, 1012, 2009",
            "1188511880, 1188511890, 1188511885",
            "222220, 222224, 222222",
            "1698522, 1698528, 0",
            "446443, 446449, 446446",
            "38593856, 38593862, 38593859",
            "565653, 565659, 565656",
            "824824821, 824824827, 824824824",
            "2121212118, 2121212124, 2121212121"
    })
    public void testAnalysisRangePart2(long min, long max, long expected) {
        long result = December2.analyseRangePart2(min, max);
        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testPermutation() {
        List<Long> permitations = December2.getPermitation(12);
        Assertions.assertEquals("[1, 2, 3, 4, 6, 12]", permitations.toString());

    }

    @Test
    public void testStringPermutation() {
        String s = "1234";
        long permitation = 2l;
        List<String> result = December2.getStringPermutation(s, permitation);
        Assertions.assertEquals("[12, 34]", result.toString());
    }

    @Test
    public void testStringPermutation2() {
        String s = "12";
        long permitation = 1l;
        List<String> result = December2.getStringPermutation(s, permitation);
        Assertions.assertEquals("[1, 2]", result.toString());
    }
}
