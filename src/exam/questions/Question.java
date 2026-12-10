
package exam.questions;

public abstract class Question {

    private int questionId;
    private String prompt;
    private Integer marks;

    public Question(int questionId, String prompt, Integer marks) {
        this.questionId = questionId;
        this.prompt = prompt;
        this.marks = marks;
    }

    public int getQuestionId() {
        return questionId;
    }

    public String getPrompt() {
        return prompt;
    }

    public Integer getMarks() {
        return marks;
    }

    public void displayQuestion() {
        System.out.println("\n" + this.toString());
    }

    public abstract double evaluate(String answer);

    @Override
    public String toString() {
        return "Q" + questionId + ": " + prompt
                + " (" + marks + " marks)";
    }
}
