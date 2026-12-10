
package exam.questions;

public class MCQQuestion extends Question {

    private String[] options;
    private Character correctOption;

    public MCQQuestion(int id, String prompt, Integer marks,
                       String[] options, Character correctOption) {

        super(id, prompt, marks);
        this.options = options;
        this.correctOption = Character.toUpperCase(correctOption);
    }

    @Override
    public double evaluate(String answer) {

        if (answer == null || answer.trim().isEmpty()) {
            return 0;
        }

        char selected = Character.toUpperCase(
                answer.trim().charAt(0));

        return selected == correctOption ? getMarks() : 0;
    }

    public void displayQuestion() {

        System.out.println(this);

        for (int i = 0; i < options.length; i++) {
            System.out.println((char) ('A' + i) + ". " + options[i]);
        }
    }
}
