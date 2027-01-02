package com.learning.fundamentals;

import java.util.Arrays;

public class FundamentalsDemo {
    public static void main(String[] args) {
        String name = "Rahul";
        int age = 25;
        double salary = 45000.50;
        boolean learningJava = true;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Learning Java: " + learningJava);

        if (age >= 18) {
            System.out.println(name + " is an adult.");
        } else {
            System.out.println(name + " is a minor.");
        }

        System.out.println("\nLoop:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Count = " + i);
        }

        int[] numbers = {10, 20, 30};
        System.out.println("\nArray: " + Arrays.toString(numbers));
        System.out.println("Sum: " + add(numbers[0], numbers[1]));

        String language = "Java";
        System.out.println("Uppercase: " + language.toUpperCase());
    }

    static int add(int first, int second) {
        return first + second;
    }
}
