
package exam.evaluation;

import exam.core.Student;

public class Result {

    private Student student;
    private double obtainedMarks;
    private double totalMarks;
    private double percentage;
    private String status;
    private String grade;

    public Result(Student student, double obtainedMarks,
                  double totalMarks) {

        this.student = student;
        this.obtainedMarks = obtainedMarks;
        this.totalMarks = totalMarks;

        if (totalMarks > 0) {
            this.percentage = (obtainedMarks / totalMarks) * 100;
        } else {
            this.percentage = 0;
        }

        this.status = percentage >= 40 ? "PASS" : "FAIL";

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }
    }

    public void displayResult() {

        System.out.println("\n========== EXAM RESULT ==========");

        System.out.println("Student Name: " + student.getName());
        System.out.println("Student ID: " + student.getStudentId());

        System.out.println("Obtained Marks: " + obtainedMarks);
        System.out.println("Total Marks: " + totalMarks);

        System.out.printf("Percentage: %.2f%%\n", percentage);

        System.out.println("Grade: " + grade);
        System.out.println("Result: " + status);

        System.out.println("=================================");
    }

    public double getPercentage() {
        return percentage;
    }

    public String getStatus() {
        return status;
    }

    public String getGrade() {
        return grade;
    }
}
