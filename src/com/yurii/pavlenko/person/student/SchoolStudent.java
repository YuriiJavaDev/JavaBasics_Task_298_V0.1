package com.yurii.pavlenko.person.student;

/**
 * Specialized class representing a school student.
 * Inherits from Student, creating a multilevel chain.
 */
public class SchoolStudent extends Student {

    /**
     * Overrides the inherited introduction with a specific message.
     */
    @Override
    public void introduce() {
        System.out.println("I am a school student.");
    }
}