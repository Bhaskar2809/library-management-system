# Library Management System

A console-based Java application to manage books and members.

## Features
- Add books and members (student or faculty)
- Search by title, author or ISBN
- Issue and return tracking
- Borrow limits by role: students 3, faculty 5
- Data saved to `library.txt`

## Concepts used
- Abstraction, inheritance, polymorphism (`Member`, `Student`, `Faculty`)
- Custom exceptions (`LibraryException` and subclasses)
- `LinkedHashMap` for books (keeps order), `HashMap` for members (fast lookup)
- File I/O with `java.nio.file`

## Run (JDK 8 or later)
    javac -d out src/*.java
    java -cp out Main
