package com.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        System.out.println(main.wordCounter("hello world,.,, qwerty,qwerty, qwerty world...",3));

    }

    private String wordCounter(String input, int n) {
        Map<String, Integer> map = new HashMap<>();

        Arrays.stream(input.replaceAll("[,.!;:'?]", " ")
                .split("\\s+"))
                .forEach(word ->  map.put(word, map.getOrDefault(word, 0) + 1));
        return map.entrySet().stream().filter(e -> e.getValue() == n).map(Map.Entry::getKey).collect(Collectors.joining(" "));
    }
}