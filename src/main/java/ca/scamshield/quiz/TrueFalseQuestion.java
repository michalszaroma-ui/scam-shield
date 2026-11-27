/*
 *  TrueFalseQuestion.java
 *
 *  Rev 2
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield.quiz;

/*
 *  question where the user marks True or False
 *  extends Question, same as MultipleChoiceQuestion
 */
public class TrueFalseQuestion extends Question {

    private boolean correctAnswer;      // true or false

    public TrueFalseQuestion(String questionText, String topic, String explanation,
            boolean correctAnswer) {
        super(questionText, topic, explanation);
        this.correctAnswer = correctAnswer;
    }

    // turns the boolean into "true"/"false" text and compares, capitals don't matter
    @Override
    public boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(String.valueOf(correctAnswer));
    }

    @Override
    public String getType() {
        return "True/False";
    }

    // always the same two options
    @Override
    public String[] getOptions() {
        return new String[]{"True", "False"};
    }

    // short if/else - if correctAnswer is true give "True", otherwise "False"
    @Override
    public String getCorrectAnswer() {
        return correctAnswer ? "True" : "False";
    }
}
