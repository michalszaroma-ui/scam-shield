/*
 *  MultipleChoiceQuestion.java
 *
 *  Rev 1
 *
 *  25/11/2026
 *
 *  @author Michal Szaroma
 */
package ca.scamshield.quiz;

/**
 * Question with four answers, only one is correct
 */
public class MultipleChoiceQuestion extends Question {

    private String[] options;
    private int correctOption;

    public MultipleChoiceQuestion(String questionText, String topic, String explanation,
            String[] options, int correctOption) {
        super(questionText, topic, explanation);   
        this.options = options;
        this.correctOption = correctOption;
    }

    @Override
    public boolean checkAnswer(String answer) {
        return options[correctOption].equals(answer);
    }

    @Override
    public String getType() {
        return "Multiple Choice";
    }

    @Override
    public String[] getOptions() {
        return options;
    }

    @Override
    public String getCorrectAnswer() {
        return options[correctOption];
    }

    @Override
    public String toString() {
        return super.toString() + " A) " + options[0] + "  B) " + options[1]
                + "  C) " + options[2] + "  D) " + options[3];
    }
}
