package com.nigam;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static void main() {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 40, 30, 90);
        String string = "swiss";
        List<String> words = Arrays.asList("Java", "Stream", "API", "Code", "Fun");

        // 1. Find maximum in a list
        int max = numbers.stream().max(Integer::compareTo).orElse(0);
        System.out.println(max);

        // 2. Sort a list of integers in descending order.
        List<Integer> descOrder = numbers.stream().sorted((a, b) -> b-a).collect(Collectors.toList());
        System.out.println(descOrder);

        //3. Find First Non-Repeated Character in a String.
        char nonRepeatingChar = (char) string.chars()
                .filter(ch -> string.indexOf(ch) == string.lastIndexOf(ch))
                .findFirst()
                .orElse(-1);

        System.out.println(nonRepeatingChar);

        //4. Find sum of numbers in a list
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);


        //5. Find duplicate element in a list.
        Set<Integer> uniqueElements = new HashSet<>();
        Set<Integer> duplicateElements = numbers.stream()
                .filter(integer -> !uniqueElements.add(integer)).collect(Collectors.toSet());
        System.out.println(uniqueElements);


        //6. Group strings by their length.
        Map<Integer, List<String>> wordGroupedByLength = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(wordGroupedByLength);


    }
}
