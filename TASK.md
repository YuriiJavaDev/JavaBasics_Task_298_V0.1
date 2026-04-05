### You're creating a data management system for a large educational institution that includes people of varying statuses, from ordinary people to school students.

#### - Create three classes that reflect this hierarchy:

- Person: The most general class, with a void introduce() method that prints "I am a person."
- Student: A class that inherits from Person.
- SchoolStudent: A class that inherits from Student.

#### - In the SchoolStudent class, override the introduce() method to print a more specific message: "I am a school student."

#### - In your main method, create a SchoolStudent object and call the introduce() method on it.

#### - Your program should show how the most specific type in the hierarchy introduces itself: "I am a school student."

```java
public class EducationLauncherApp {
    public static void main(String[] args) {
        // Create the most specific type in the hierarchy—a student
        SchoolStudent schoolStudent = new SchoolStudent();

        // Call the overridden introduce() method
        // Expected output: "I am a student."
        schoolStudent.introduce();
    }
}
```
