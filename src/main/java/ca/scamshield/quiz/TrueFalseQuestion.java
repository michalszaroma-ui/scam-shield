/*
 *  TrueFalseQuestion.java
 *
 *  Rev 1
 *
 *  25/11/2026
 *
 *  @author Michal Szaroma
 */
package ca.scamshield.quiz;

/**
 * User marks True or False
 */
public class TrueFalseQuestion extends Question {

    private boolean correctAnswer;   

    public TrueFalseQuestion(String questionText, String topic, String explanation,
                             boolean correctAnswer) {
        super(questionText, topic, explanation);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(String.valueOf(correctAnswer));
    }

    @Override
    public String getType() {
        return "True/False";
    }

    @Override
    public String[] getOptions() {
        return new String[] {"True", "False"};
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer ? "True" : "False";
    }
}
