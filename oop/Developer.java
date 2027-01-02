package com.learning.oop;

public class Developer extends Person {
    private final String language;

    public Developer(String name, String language) {
        super(name);
        this.language = language;
    }

    @Override
    public void introduce() {
        System.out.println("Hi, I am " + getName() + " and I develop in " + language + ".");
    }
}
