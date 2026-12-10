
package exam;

import java.util.Scanner;

import exam.core.Student;
import exam.core.ExamPaper;
import exam.core.ExamRunner;
import exam.questions.Question;
import exam.questions.MCQQuestion;
import exam.questions.DescriptiveQuestion;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("      ONLINE EXAMINATION SYSTEM");
        System.out.println("======================================");

        // Student Registration

        System.out.println("\n--- Student Registration ---");

        String id;

        while (true) {
            System.out.print("Enter Student USN: ");
            id = sc.nextLine().trim().toUpperCase();

            if (id.matches("^[0-9][A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{3}$")) {
                break;
            } else {
                System.out.println("Invalid USN! Please enter a valid USN.");
            }
        }

        String name;

        while (true) {
            System.out.print("Enter Student Name: ");
            name = sc.nextLine().trim();

            if (name.matches("[a-zA-Z ]+")) {
                break;
            } else {
                System.out.println("Invalid name! Enter alphabets only.");
            }
        }

        String email;

        while (true) {
            System.out.print("Enter Student Email: ");
            email = sc.nextLine().trim();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                break;
            } else {
                System.out.println("Invalid email! Please enter a valid email.");
            }
        }

        // Create Student

        Student student = new Student(id, name, email);

        System.out.println("\n--- Student Details ---");
        student.displayStudentDetails();

        // Create Examination Paper

        ExamPaper<Question> paper = new ExamPaper<>();

        // Add MCQ Questions

        paper.addQuestion(new MCQQuestion(
                1,
                "Which keyword is used to inherit a class in Java?",
                5,
                new String[]{"implements", "extends", "import", "package"},
                'B'
        ));

        paper.addQuestion(new MCQQuestion(
                2,
                "Which method is the entry point of Java?",
                5,
                new String[]{"start()", "run()", "main()", "execute()"},
                'C'
        ));

        paper.addQuestion(new MCQQuestion(
                3,
                "Which data type stores true or false?",
                5,
                new String[]{"int", "char", "boolean", "float"},
                'C'
        ));

        // Add Descriptive Questions

        
// Add Descriptive Questions

paper.addQuestion(new DescriptiveQuestion(
        4,
        "What is inheritance in Java?",
        5,
        new String[]{
            "inheritance",
            "class",
            "properties",
            "parent",
            "child"
        }
));

paper.addQuestion(new DescriptiveQuestion(
        5,
        "What is polymorphism in Java?",
        5,
        new String[]{
            "polymorphism",
            "object",
            "many",
            "forms",
            "methods"
        }
));


        // Display Examination Details

        System.out.println("\n======================================");
        System.out.println("       EXAMINATION DETAILS");
        System.out.println("======================================");

        System.out.println("Total Questions: " + paper.getQuestionCount());
        System.out.println("Total Marks: " + paper.calculateTotalMarks());
        System.out.println("MCQ Questions: 3");
        System.out.println("Descriptive Questions: 2");

        // Start Examination

        System.out.println("\n======================================");
        System.out.println("       STARTING EXAMINATION");
        System.out.println("======================================");

        ExamRunner runner = new ExamRunner();
        runner.startExam(student, paper);

        sc.close();
    }
}
