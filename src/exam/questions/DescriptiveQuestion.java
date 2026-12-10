
package exam.questions;

public class DescriptiveQuestion extends Question {

    private String[] keywords;

    public DescriptiveQuestion(int id, String prompt,
                               Integer marks, String[] keywords) {

        super(id, prompt, marks);
        this.keywords = keywords;
    }

    @Override
    public double evaluate(String answer) {

        if (answer == null || answer.trim().isEmpty()) {
            return 0;
        }

        if (keywords == null || keywords.length == 0) {
            return 0;
        }

        int matchedKeywords = 0;

        String studentAnswer = answer.toLowerCase();

        for (String keyword : keywords) {

            if (keyword != null && !keyword.trim().isEmpty()) {

                String pattern = "(?i)\\b"
                        + java.util.regex.Pattern.quote(keyword.trim().toLowerCase())
                        + "\\b";

                if (java.util.regex.Pattern.compile(pattern)
                        .matcher(studentAnswer).find()) {

                    matchedKeywords++;
                }
            }
        }

        double score = (double) matchedKeywords / keywords.length;

        return score * getMarks();
    }
}
