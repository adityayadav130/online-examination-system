
package exam.core;

import exam.questions.Question;

public class Examination {

    private String examId;
    private String examTitle;
    private int duration;
    private ExamPaper<Question> examPaper;

    public Examination(String examId, String examTitle,
                       int duration, ExamPaper<Question> examPaper) {

        this.examId = examId;
        this.examTitle = examTitle;
        this.duration = duration;
        this.examPaper = examPaper;
    }

    public String getExamId() {
        return examId;
    }

    public String getExamTitle() {
        return examTitle;
    }

    public int getDuration() {
        return duration;
    }

    public ExamPaper<Question> getExamPaper() {
        return examPaper;
    }

    public void displayExamDetails() {

        System.out.println("Exam ID: " + examId);
        System.out.println("Exam Title: " + examTitle);
        System.out.println("Duration: " + duration + " minutes");

        System.out.println("Total Questions: "
                + examPaper.getQuestionCount());

        System.out.println("Total Marks: "
                + examPaper.calculateTotalMarks());
    }
}
