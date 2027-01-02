package com.learning.jvm;

class DemoUser {
    private final String name;

    DemoUser(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "DemoUser{name='" + name + "'}";
    }
}

public class MemoryReferenceDemo {
    public static void main(String[] args) {
        DemoUser firstReference = new DemoUser("Rahul");
        DemoUser secondReference = firstReference;

        System.out.println(firstReference);
        System.out.println(secondReference);

        firstReference = null;

        // The object is still reachable through secondReference.
        System.out.println("Still reachable: " + secondReference);

        secondReference = null;

        // Now the object may be eligible for garbage collection,
        // assuming no other references to it exist.
        System.out.println("Both local references are now null.");
        System.out.println("GC timing is decided by the JVM; it is not immediate.");
    }
}
