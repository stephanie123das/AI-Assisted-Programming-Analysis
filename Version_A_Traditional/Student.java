package manual_version;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student {
    private String studentId;
    private String name;
    private List<Course> enrolledCourses;
    private Map<String, Double> grades;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.enrolledCourses = new ArrayList<Course>();
        this.grades = new HashMap<String, Double>();
    }

    public void enrollInCourse(Course course, double grade) {
        if (course == null) {
            System.out.println("Error: Cannot enroll in a null course.");
            return;
        }

        if (grade < 0.0 || grade > 4.0) {
            System.out.println("Error: Grade must be between 0.0 and 4.0.");
            return;
        }

        // Traditional sequence lookup to catch duplicate enrollment items
        boolean alreadyEnrolled = false;
        for (int i = 0; i < enrolledCourses.size(); i++) {
            if (enrolledCourses.get(i).getCourseCode().equals(course.getCourseCode())) {
                alreadyEnrolled = true;
                break;
            }
        }

        if (alreadyEnrolled) {
            System.out.println("Student is already enrolled in " + course.getCourseCode());
        } else {
            enrolledCourses.add(course);
            grades.put(course.getCourseCode(), grade);
            System.out.println("Successfully enrolled in: " + course.getTitle());
        }
    }

    public double calculateGPA() {
        if (enrolledCourses.isEmpty()) {
            return 0.0;
        }

        double totalWeightedPoints = 0.0;
        int totalCredits = 0;

        // Classic sequential index-based loop processing
        for (int i = 0; i < enrolledCourses.size(); i++) {
            Course currentCourse = enrolledCourses.get(i);
            int courseCredits = currentCourse.getCredits();

            double numericalGrade = 0.0;
            if (grades.containsKey(currentCourse.getCourseCode())) {
                numericalGrade = grades.get(currentCourse.getCourseCode());
            }

            totalWeightedPoints += (numericalGrade * courseCredits);
            totalCredits += courseCredits;
        }

        if (totalCredits == 0) {
            return 0.0;
        }

        return totalWeightedPoints / totalCredits;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
}