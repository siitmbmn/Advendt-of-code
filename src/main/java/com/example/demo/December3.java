package com.example.demo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

public class December3 {

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/main/resources/december3.csv");
        FileReader fileReader = new FileReader(file);
        List<String> parts = new java.io.BufferedReader(fileReader).lines().toList();
        long result = 0;
        for (String line : parts) {
            List<String> batteries = List.of(line.split(""));
            result += getJolts(batteries, 12);

        }
        System.out.println("Jolts: " + result);
    }

    public static int getJolts(List<String> batteries) {
        List<String> firstSubList = batteries.subList(0, batteries.size() - 1);
        String max = firstSubList.stream().max(String::compareTo).get();
        int indexOfMax = firstSubList.indexOf(max);

        List<String> secondSubList = batteries.subList(indexOfMax + 1, batteries.size());
        String secondMax = secondSubList.stream().max(String::compareTo).get();

        return Integer.parseInt(max + secondMax);
    }

    public static long getJolts(List<String> batteries, int length) {
        String result = "";
        for(int i = length; i > 0; i--) {
            String max = getMax(batteries, i-1);
            result += max;
            int indexOfMax = batteries.indexOf(max);
            batteries = batteries.subList(indexOfMax + 1, batteries.size());
        }

        return Long.parseLong(result);
    }

    public static String getMax(List<String> batteries, int length) {
        List<String> subList = batteries.subList(0, batteries.size()-length);
        return subList.stream().max(String::compareTo).get();
    }

}
