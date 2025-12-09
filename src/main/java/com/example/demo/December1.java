package com.example.demo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

public class December1 {

    public static void main(String[] args) throws FileNotFoundException {
        December1 december1 = new December1();
        File file = new File("src/main/resources/december1.csv");
        List<String> instructions = december1.parseInput(file);
        int start = 50;
        int password = december1.getPassword(instructions, start);
        System.out.println("Password: " + password);
    }

    public int getPassword(List<String> instructions, int start) {
        int result = 0;
        for (String instruction : instructions) {
            String letter = instruction.substring(0, 1);
            String number = instruction.substring(1, instruction.length());
            int digit = Integer.parseInt(number);
            start = instruction(letter, digit, start);
            if (start == 0) {
                result++;
            }
        }
        return result;
    }

    public int instruction(String letter, int digit, int start) {
        if (letter.equals("R")) {
            start += digit;
            while (start > 99) {
                start -= 100;
            }

        } else {
            start -= digit;
            while (start < 0) {
                start += 100;
            }
        }
        return start;
    }

    public List<String> parseInput(File file) throws FileNotFoundException {
        FileReader fileReader = new FileReader(file);
        return new java.io.BufferedReader(fileReader).lines().toList();
    }
}
