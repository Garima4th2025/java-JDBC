import java.util.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentStream {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Garima", 80),
                new Student("Riya", 70),
                new Student("Shivam", 90),
                new Student("Priya", 65),
                new Student("Kavya", 78)
        );

        System.out.println("Students scoring above 75 (sorted by marks):");

        students.stream()
                .filter(s -> s.marks > 75) 
                .sorted((s1, s2) -> Integer.compare(s1.marks, s2.marks)) // sort by marks ascending
                .map(s -> s.name) 
                .forEach(System.out::println); 
    }
}
