# Educational System: Multilevel Inheritance (JavaBasics_Task_298_V0.1)

## 📖 Description
In complex organizational structures, entities often follow a multi-layered classification. This project demonstrates **Multilevel Inheritance**, where a subclass acts as a superclass for another class. We establish a chain: `Person` (Grandparent) → `Student` (Parent) → `SchoolStudent` (Child). This architecture shows how behavior can be passed down through multiple generations and how the most specific implementation in the chain takes precedence when a method like `introduce()` is overridden.

## 📋 Requirements Compliance
- **Multilevel Hierarchy**: Created a three-level inheritance chain using the `extends` keyword twice.
- **Method Overriding**: Redefined the `introduce()` method at the leaf level (`SchoolStudent`) to provide specific logic.
- **Behavior Inheritance**: Verified that intermediate classes correctly pass down inherited members.
- **Professional Structure**: Refactored code into `person`, `student`, and `app` packages for clear domain boundaries.

## 🚀 Architectural Stack
- Java 8+ (Multilevel Inheritance, Method Overriding, Polymorphism)

## 🏗️ Implementation Details
- **Person**: The root superclass of the entire hierarchy.
- **Student**: An intermediate class inheriting from Person.
- **SchoolStudent**: The most specialized class inheriting from Student.
- **EducationLauncherApp**: The bootstrap class for testing the hierarchy.

## 📋 Expected result
```text
I am a school student.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_298/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── EducationLauncherApp.java
    │                 └── person/
    │                     ├── Person.java
    │                     └── student/
    │                         ├── Student.java
    │                         └── SchoolStudent.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.person.student.SchoolStudent;

public class EducationLauncherApp {

    public static void main(String[] args) {

        SchoolStudent schoolStudent = new SchoolStudent();
        schoolStudent.introduce();
    }
}
```
```java
package com.yurii.pavlenko.person;

public class Person {

    public void introduce() {
        System.out.println("I am a person.");
    }
}
```
```java
package com.yurii.pavlenko.person.student;

import com.yurii.pavlenko.person.Person;

public class Student extends Person {
    // Inherits introduce() from Person
}
```
```java
package com.yurii.pavlenko.person.student;

public class SchoolStudent extends Student {

    @Override
    public void introduce() {
        System.out.println("I am a school student.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
