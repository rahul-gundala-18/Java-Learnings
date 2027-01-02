// first create .java file then run file name in terminal by javac <file_name>
// To run the project run < java file_name without extension>

// If you have multiple java files in a project then < javac *.java > command helps to build all the java files


// Instance - Instance can be created in the format of < ClassName objectName = new ClassName(); >

// We have 3 types of scopes - Method Scope , Block Scope, Loop Scope

/*

We have 2 data types. They are :
1) Primitive
2) Non-Primitive

Primitive data types are : byte , short , long, int , char, boolean, float and double

Non-Primitive are : String , Array, class. 
These are considered as non-primitive because these are stored as objects and have thier individual method to enhance their usage. String is also stored as object reference only.

*/


/* JAVA OOPS */

OOP stands for Object-Oriented Programming.

Procedural programming is about writing procedures or methods that perform operations on the data, while object-oriented programming is about creating objects that contain both data and methods.

OOP is ideal for building scalable, reusable, and maintainable code.

Object-oriented programming has several advantages over procedural programming:

OOP provides a clear structure for the programs
OOP helps to keep the Java code DRY "Don't Repeat Yourself", and makes the code easier to maintain, modify and debug
OOP makes it possible to create full reusable applications with less code and shorter development time



/* Java Classes/Objects */
Java is an object-oriented programming language.

Everything in Java is associated with classes and objects, along with its attributes and methods. For example: in real life, a car is an object. The car has attributes, such as weight and color, and methods, such as drive and brake.

A Class is like an object constructor, or a "blueprint" for creating objects.


/* Java Constructors */
A constructor in Java is a special method that is used to initialize objects.

The constructor is called when an object of a class is created.

It can be used to set initial values for object attributes:

Note that the constructor name must match the class name, and it cannot have a return type (like void).

Also note that the constructor is called when the object is created.

All classes have constructors by default: if you do not create a class constructor yourself, Java creates one for you. However, then you are not able to set initial values for object attributes.

Constructors can also take parameters, which is used to initialize attributes.


# Java Learnings – Core Java Starter

A beginner-friendly Core Java practice project with runnable examples, organized by topic.
It uses **Java 17** and **Maven**.

## Requirements

- JDK 17 or newer
- Maven 3.8+ (optional, but recommended)
- A terminal / PowerShell

Check your setup:

```powershell
java -version
javac -version
mvn -version
```

## Project structure

```text
Java-Learnings-Starter/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/learning/
                ├── fundamentals/
                ├── oop/
                ├── collections/
                ├── exceptions/
                ├── streams/
                ├── generics/
                ├── files/
                ├── multithreading/
                └── jvm/
```

## Run the examples

### Option 1: Compile everything with Maven

From the folder containing `pom.xml`:

```powershell
mvn clean compile
```

Run any example using Maven's exec plugin. For example:

```powershell
mvn exec:java "-Dexec.mainClass=com.learning.fundamentals.FundamentalsDemo"
mvn exec:java "-Dexec.mainClass=com.learning.oop.OopDemo"
mvn exec:java "-Dexec.mainClass=com.learning.collections.CollectionsDemo"
mvn exec:java "-Dexec.mainClass=com.learning.exceptions.ExceptionDemo"
mvn exec:java "-Dexec.mainClass=com.learning.streams.StreamsDemo"
mvn exec:java "-Dexec.mainClass=com.learning.generics.GenericsDemo"
mvn exec:java "-Dexec.mainClass=com.learning.files.FileDemo"
mvn exec:java "-Dexec.mainClass=com.learning.multithreading.MultithreadingDemo"
mvn exec:java "-Dexec.mainClass=com.learning.jvm.MemoryReferenceDemo"
```

### Option 2: Compile and run with `javac` / `java`

From the project root:

```powershell
New-Item -ItemType Directory -Force out
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out com.learning.fundamentals.FundamentalsDemo
```

Replace the final class name to run another example. On macOS/Linux, compile with:

```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out com.learning.fundamentals.FundamentalsDemo
```

## Topics included

1. **Fundamentals** – variables, primitive types, conditions, loops, methods, arrays and strings.
2. **OOP** – classes, objects, constructors, encapsulation, inheritance, overriding and polymorphism.
3. **Collections** – `List`, `Set`, `Map`, and iteration.
4. **Exception handling** – `try`, `catch`, `finally`, `throw`, and custom exceptions.
5. **Streams and lambdas** – filtering, mapping and collecting.
6. **Generics** – reusable type-safe classes and methods.
7. **File handling** – reading and writing text files using `Path` and `Files`.
8. **Multithreading** – creating threads and using an executor.
9. **JVM basics** – references and reachability (a small conceptual demonstration).

## Suggested learning order

Start with `FundamentalsDemo`, then `OopDemo`, `CollectionsDemo`, `ExceptionDemo`, `StreamsDemo`, and the remaining examples.

## Important notes

- These examples are intentionally small and use console output so you can experiment.
- The JVM decides when eligible objects are garbage-collected. Setting a reference to `null` does not force immediate collection.
- Avoid calling `System.gc()` as a normal memory-management strategy.
- The `FileDemo` writes a file named `java-learning-demo.txt` in the current working directory.
- This is a Core Java practice project, not a Spring Boot application. Spring Boot can be added as a separate Maven project once the fundamentals are comfortable.









































































