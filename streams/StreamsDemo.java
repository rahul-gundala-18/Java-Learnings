package com.learning.streams;

import java.util.List;

public class StreamsDemo {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        List<Integer> doubledEvenNumbers = numbers.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * 2)
                .toList();

        System.out.println("Original: " + numbers);
        System.out.println("Even numbers doubled: " + doubledEvenNumbers);
    }
}
