package com.example.demo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class December2 {

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/main/resources/december2.csv");
        long result = getSum(new java.io.BufferedReader(new java.io.FileReader(file)).lines().toList());
        System.out.println("Sum: " + result);
    }

    public static long analyseRange(long min, long max) {
        long sum = 0;
        for (long i = min; i <= max; i++) {
            String s = Long.toString(i);
            if(s.length() % 2 != 0) {
                continue;
            }
            String part1 = s.substring(0, s.length() / 2);
            String part2 = s.substring(s.length() / 2);
            if(part1.equals(part2)) {
                sum += i;
            }
        }
        return sum;
    }

    public static long analyseRangePart2(long min, long max) {
        long sum = 0;
        for(long i = min; i <= max; i++) {
            String s = Long.toString(i);
            List<Long> permitations = getPermitation(s.length());
            for(Long permitation : permitations) {
                List<String> permStrings = getStringPermutation(s, permitation);
                if(isValidPermutation(permStrings)) {
                    sum += i;
                    break;
                }
            }
        }
        return sum;
    }

    public static boolean isValidPermutation(List<String> permStrings) {
        if(permStrings.size() == 1) {
            return false;
        }
        String first = permStrings.get(0);
        for(String permString : permStrings) {
            if(!first.equals(permString)) {
                return false;
            }
        }
        return true;
    }

    public static List<String> getStringPermutation(String s, long length) {
        List<String> result = new ArrayList<>();
        for(int i = 0; i < s.length(); i+= length) {
            result.add(s.substring(i, (int) (i+length)));
        }
        return result;
    }

    public static List<Long> getPermitation(long n) {
        List<Long> result = new ArrayList<>();
        for(long i = 1; i <= n; i++) {
            if(n % i == 0) {
                result.add(i);
            }
        }
        return result;
    }

    public static long getSum(List<String> input) {
        long total = 0;
        for (String line : input) {
            String[] parts = line.split(",");
            for(String part : parts) {
                String[] range = part.split("-");
                long min = Long.parseLong(range[0].trim());
                long max = Long.parseLong(range[1].trim());
                total += analyseRangePart2(min, max);
                //total += analyseRange(min, max);
            }
        }
        return total;
    }
}
