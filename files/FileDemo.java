package com.learning.files;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDemo {
    public static void main(String[] args) {
        Path file = Path.of("java-learning-demo.txt");

        try {
            Files.writeString(file, "Hello from Java file handling!\n");
            String content = Files.readString(file);
            System.out.println("File content: " + content);
            System.out.println("File location: " + file.toAbsolutePath());
        } catch (IOException exception) {
            System.err.println("File operation failed: " + exception.getMessage());
        }
    }
}
