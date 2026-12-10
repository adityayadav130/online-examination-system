
package exam.evaluation;

import exam.questions.Question;

public class Grader {

    // Evaluate a single question
    public double evaluateAnswer(Question question, String answer) {

        return question.evaluate(answer);
    }

    // Recursively calculate total score
    public double calculateTotalScore(
            Question[] questions, String[] answers, int index) {

        if (index == questions.length) {
            return 0;
        }

        double currentMarks =
                questions[index].evaluate(answers[index]);

        return currentMarks +
                calculateTotalScore(questions, answers, index + 1);
    }
}
