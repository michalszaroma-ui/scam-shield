/*
 *  QuizAttempt.java
 *
 *  Rev 2
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield.quiz;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*
 *  one finished quiz - who took it, topic, score and date
 *  Serializable = can be saved to scores.dat
 *  Comparable lets Java decide which attempt is better scored
 */
public class QuizAttempt implements Serializable, Comparable<QuizAttempt> {

    private String playerName;
    private String topic;
    private int score;
    private int totalQuestions;
    private LocalDate date;

    public QuizAttempt(String playerName, String topic, int score, int totalQuestions) {
        this.playerName = playerName;
        this.topic = topic;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.date = LocalDate.now();       // today's date
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getTopic() {
        return topic;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    // score as percentage, the if stops dividing by 0
    public int getPercentage() {
        if (totalQuestions == 0) {
            return 0;
        }
        return score * 100 / totalQuestions;
    }

    // compares two scores as percentage, picks better one
    // gives back a minus number, 0 or a plus number - Collections.max() in ScoreHistory uses this
    @Override
    public int compareTo(QuizAttempt other) {
        return Integer.compare(this.getPercentage(), other.getPercentage());
    }

    // one line for the history list, date shown the Irish way
    @Override
    public String toString() {
        String day = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return playerName + " - " + topic + " - " + score + "/" + totalQuestions
                + " (" + getPercentage() + "%) - " + day;
    }
}
