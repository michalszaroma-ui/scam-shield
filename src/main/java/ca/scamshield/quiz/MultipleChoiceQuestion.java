/*
 *  MultipleChoiceQuestion.java
 *
 *  Rev 2
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield.quiz;

/*
 *  question with four answers, only one is correct
 *  extends Question so it gets text, topic and explanation from the parent
 */
public class MultipleChoiceQuestion extends Question {

    private String[] options;       // the 4 answers, A to D
    private int correctOption;      // position of the right one, 0 = A, 1 = B, 2 = C, 3 = D

    public MultipleChoiceQuestion(String questionText, String topic, String explanation,
            String[] options, int correctOption) {
        super(questionText, topic, explanation);   // parent constructor fills the shared fields
        this.options = options;
        this.correctOption = correctOption;
    }

    // correct if the chosen text matches the text of the right option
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

    // parent's toString() plus the four answers on the end
    @Override
    public String toString() {
        return super.toString() + " A) " + options[0] + "  B) " + options[1]
                + "  C) " + options[2] + "  D) " + options[3];
    }
}
