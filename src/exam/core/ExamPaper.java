
package exam.core;

import java.util.ArrayList;
import exam.questions.Question;

public class ExamPaper<T extends Question> {

    private ArrayList<T> questions;

    public ExamPaper() {
        questions = new ArrayList<>();
    }

    public void addQuestion(T question) {
        questions.add(question);
    }

    public void displayAllQuestions() {

        for (T question : questions) {
            System.out.println(question);
        }
    }

    public int getQuestionCount() {
        return questions.size();
    }

    public double calculateTotalMarks() {

        double total = 0;

        for (T question : questions) {
            total += question.getMarks();
        }

        return total;
    }

public ArrayList<T> getQuestions() {
    return questions;
}

}

