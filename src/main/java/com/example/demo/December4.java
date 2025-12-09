package com.example.demo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;


public class December4 {

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/main/resources/december4.csv");
        FileReader fileReader = new FileReader(file);
        List<String> parts = new java.io.BufferedReader(fileReader).lines().toList();
        int result = movablePaperRolls(makeMatrix(parts));
        System.out.println("Movable Rolls: " + result);
    }

    public static List<List<String>> makeMatrix(List<String> parts) {
        List<List<String>> matrix = new java.util.ArrayList<>();
        for (String line : parts) {
            matrix.add( List.of(line.split("")));
        }
        return matrix;
    }

    public static int movablePaperRolls(List<List<String>> matrix) {
        int count = 0;
        for (int i = 0; i < matrix.size(); i++) {
            for (int j = 0; j < matrix.get(i).size(); j++) {
                String cell = matrix.get(i).get(j);
                if (cell.equals("@")) {
                    count += isMovable(matrix, i, j);
                }
            }
        }
        return count;
    }

    public static int isMovable(List<List<String>> matrix, int row, int col) {
        int count = 0;
        count += checkPaperRolls(matrix, row - 1, col);
        count += checkPaperRolls(matrix, row - 1, col - 1);
        count += checkPaperRolls(matrix, row - 1, col + 1);
        count += checkPaperRolls(matrix, row, col - 1);
        count += checkPaperRolls(matrix, row, col + 1);
        count += checkPaperRolls(matrix, row + 1, col);
        count += checkPaperRolls(matrix, row + 1, col - 1);
        count += checkPaperRolls(matrix, row + 1, col + 1);

        if (count < 4) {
            return 1;
        }

        return 0;
    }

    private static int checkPaperRolls(List<List<String>> matrix, int row, int col) {
        if (row < 0 || row >= matrix.size() || col < 0 || col >= matrix.get(row).size()) {
            return 0;
        }

        String cell = matrix.get(row).get(col);
        if (cell.equals("@")) {
            return 1;
        }
        return 0;
    }
}
