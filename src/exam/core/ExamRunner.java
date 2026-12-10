
package exam.core;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import exam.questions.Question;
import exam.questions.MCQQuestion;
import exam.evaluation.Result;
import exam.threads.ExamTimer;

public class ExamRunner {

    private Scanner scanner = new Scanner(System.in);

    public void startExam(Student student,
                          ExamPaper<? extends Question> paper) {

        double obtainedMarks = 0;

        System.out.println("\n================================");
        System.out.println("       EXAMINATION STARTED");
        System.out.println("================================");

        System.out.println("Student: " + student.getName());

        ArrayList<? extends Question> questions = paper.getQuestions();

        ExamTimer timer = new ExamTimer(1);
        timer.start();

        BlockingQueue<String> answerQueue =
                new LinkedBlockingQueue<>();

        Thread inputThread = new Thread(() -> {
            while (!timer.isTimeExpired()) {
                try {
                    String answer = scanner.nextLine();
                    answerQueue.put(answer);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        inputThread.setDaemon(true);
        inputThread.start();

        // Question-wise marks
        ArrayList<Double> questionScores = new ArrayList<>();

        try {

            for (Question question : questions) {

                if (timer.isTimeExpired()) {
                    break;
                }

                question.displayQuestion();

                if (question instanceof MCQQuestion) {
                    System.out.print("Enter your answer (A/B/C/D): ");
                } else {
                    System.out.print("Enter your descriptive answer: ");
                }

                System.out.flush();

                String answer = null;

                while (answer == null && !timer.isTimeExpired()) {
                    answer = answerQueue.poll(
                            200, TimeUnit.MILLISECONDS
                    );
                }

                if (timer.isTimeExpired()) {
                    break;
                }

                double marksObtained = 0;

                if (answer != null) {
                    marksObtained = question.evaluate(answer);
                }

                obtainedMarks += marksObtained;
                questionScores.add(marksObtained);

                System.out.println("Marks Awarded: "
                        + marksObtained + " / " + question.getMarks());

            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Examination interrupted.");

        } finally {

            timer.cancelTimer();
        }

        // Display Question-wise Result

        System.out.println("\n================================");
        System.out.println("      QUESTION-WISE RESULT");
        System.out.println("================================");

        for (int i = 0; i < questionScores.size(); i++) {

            Question question = questions.get(i);

            System.out.println("Q" + question.getQuestionId()
                    + ": " + questionScores.get(i)
                    + " / " + question.getMarks());
        }

        System.out.println("================================");

        double totalMarks = paper.calculateTotalMarks();

        System.out.println("\nExam Submitted Successfully!");

        Result result = new Result(
                student,
                obtainedMarks,
                totalMarks
        );

        result.displayResult();

        System.out.println("\nExamination Completed!");
    }
}
