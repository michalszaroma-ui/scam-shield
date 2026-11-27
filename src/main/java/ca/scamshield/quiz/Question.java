/*
 *  Question.java
 *
 *  Rev 2
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield.quiz;

import java.io.Serializable;

/*
 *  abstract parent class for every quiz question
 *  holds what every question has - text, topic and explanation
 *
 *  abstract = you can't make a plain Question, only a child of it
 *  (MultipleChoiceQuestion or TrueFalseQuestion)
 *  each child decides on its own how to check the answer
 *
 *  Serializable = questions can be saved to a file
 */
public abstract class Question implements Serializable {

    // protected so the child classes can use them too
    protected String questionText;
    protected String topic;
    protected String explanation;

    // children call this with super(...)
    public Question(String questionText, String topic, String explanation) {

        this.questionText = questionText;
        this.topic = topic;
        this.explanation = explanation;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getTopic() {
        return topic;
    }

    public String getExplanation() {
        return explanation;
    }

    // abstract methods - no body here, every child class must write its own version
    public abstract boolean checkAnswer(String answer); // checks if the answer is correct

    public abstract String getType(); // "Multiple Choice" or "True/False"

    public abstract String[] getOptions(); // answers shown to the user (4 or 2)

    public abstract String getCorrectAnswer();            // shown when the user gets it wrong

    // getType() here runs the child's version - that's polymorphism
    @Override
    public String toString() {
        return "[" + topic + "] " + questionText + " (" + getType() + ")";
    }
}
