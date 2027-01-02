package com.learning.collections;

import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> languages = new ArrayList<>(List.of("Java", "JavaScript", "Python"));
        languages.add("TypeScript");
        System.out.println("List (ordered, allows duplicates): " + languages);

        Set<String> uniqueLanguages = new LinkedHashSet<>(languages);
        uniqueLanguages.add("Java");
        System.out.println("Set (unique values): " + uniqueLanguages);

        Map<Integer, String> users = new HashMap<>();
        users.put(101, "Rahul");
        users.put(102, "Asha");
        System.out.println("Map value for key 101: " + users.get(101));

        for (Map.Entry<Integer, String> entry : users.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
