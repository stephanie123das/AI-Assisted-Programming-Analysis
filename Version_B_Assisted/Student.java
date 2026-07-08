package ai_assisted_version;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Student {

    // =========================================================================
    // [MANUALLY WRITTEN]
    // Purpose: Core structural class properties and constructor definitions.
    // =========================================================================
    private String studentId;
    private String name;
    private List<Course> enrolledCourses;
    private Map<String, Double> grades;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    // =========================================================================
    // [AI-GENERATED SECTIONS]
    // Prompt Used: "Refactor this enrollment validation method to throw custom
    // exceptions and leverage Java Optional containers for modern null checks."
    // =========================================================================
    public void enrollInCourse(Course course, double grade) {
        Course validatedCourse = Optional.ofNullable(course)
                .orElseThrow(() -> new IllegalArgumentException("Course data structure cannot be null."));

        if (grade < 0.0 || grade > 4.0) {
            throw new IllegalArgumentException("Academic entry error: Grade must be within 0.0 - 4.0 bounds.");
        }

        enrolledCourses.add(validatedCourse);
        grades.put(validatedCourse.getCourseCode(), grade);
    }

    // =========================================================================
    // [AI-GENERATED SECTIONS]
    // Prompt Used: "Rewrite my manual index loop GPA calculation into a tight
    // functional stream pipeline checking safely against division by zero errors."
    // =========================================================================
    public double calculateGPA() {
        if (enrolledCourses.isEmpty()) {
            return 0.0;
        }

        double totalWeightedPoints = enrolledCourses.stream()
                .mapToDouble(c -> grades.getOrDefault(c.getCourseCode(), 0.0) * c.getCredits())
                .sum();

        int totalCredits = enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();

        return totalCredits == 0 ? 0.0 : totalWeightedPoints / totalCredits;
    }

    // =========================================================================
    // [MANUALLY WRITTEN]
    // Purpose: Standard structural data encapsulation accessors.
    // =========================================================================
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
}
