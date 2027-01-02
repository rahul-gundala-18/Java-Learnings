package com.learning.generics;

public class GenericsDemo {
    public static void main(String[] args) {
        Box<String> messageBox = new Box<>();
        messageBox.set("Hello Java");
        System.out.println(messageBox.get());

        Box<Integer> numberBox = new Box<>();
        numberBox.set(42);
        System.out.println(numberBox.get());
    }
}
