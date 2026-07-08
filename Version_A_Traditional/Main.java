package manual_version;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- RUNNING TRADITIONAL VERSION A ---");

        // 1. Create a student and some courses
        Student student = new Student("STU1001", "Alex Mercer");
        Course javaProg = new Course("CS201", "Java Programming", 4);
        Course stats = new Course("STAT302", "Statistical Inference", 3);

        // 2. Enroll the student and assign grades
        student.enrollInCourse(javaProg, 4.0); // Grade A (4.0)
        student.enrollInCourse(stats, 3.0); // Grade B (3.0)

        // Test duplicate protection logic
        student.enrollInCourse(javaProg, 4.0);

        // 3. Calculate and display GPA
        double finalGPA = student.calculateGPA();
        System.out.println("\n--- Student Profile Summary ---");
        System.out.println("ID: " + student.getStudentId());
        System.out.println("Name: " + student.getName());
        System.out.println("Calculated Cumulative GPA: " + finalGPA);
    }
}
