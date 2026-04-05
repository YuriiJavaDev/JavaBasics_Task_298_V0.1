package com.yurii.pavlenko.app;

import com.yurii.pavlenko.person.student.SchoolStudent;

/**
 * Entry point for demonstrating multilevel inheritance and overriding.
 */
public class EducationLauncherApp {

    public static void main(String[] args) {
        // Instantiate the most specific class in the hierarchy
        SchoolStudent schoolStudent = new SchoolStudent();

        // The JVM finds the most specific 'introduce' implementation
        schoolStudent.introduce();
    }
}