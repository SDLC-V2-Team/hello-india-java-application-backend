# Hello India

A minimal standalone Java console application that prints "Hello India".

## Getting Started

### Prerequisites
- Java 11 or higher
- Apache Maven (optional for building)

### Running the Application

#### Using Maven
```bash
mvn compile exec:java -Dexec.mainClass="com.example.HelloIndia"
```
Or build and run the JAR:
```bash
mvn package
java -jar target/hello-india-1.0.0.jar
```

#### Without Maven
```bash
javac src/main/java/com/example/HelloIndia.java
java com.example.HelloIndia
```

### Running Tests
```bash
mvn test
```

## Architecture

Based on ADR-001, the application is a single class with a `main` method that prints to standard output. No external dependencies are required for runtime.

## License
This project is for demonstration purposes only.
