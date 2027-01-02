package com.learning.oop;

public class OopDemo {
    public static void main(String[] args) {
        Person person = new Person("Asha");
        Person developer = new Developer("Rahul", "Java");

        person.introduce();
        developer.introduce(); // Runtime polymorphism: Developer's override is called.

        // Encapsulation: name is private and is read through getName().
        System.out.println("Developer name: " + developer.getName());
    }
}
