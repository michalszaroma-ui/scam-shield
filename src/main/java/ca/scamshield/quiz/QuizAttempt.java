/*
 *  QuizAttempt.java
 *
 *  Rev 1
 *
 *  26/11/2026
 *
 *  @author Michal Szaroma
 */
package ca.scamshield.quiz;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*
 *  quiz - who took it, topic, score and date
 *  Comparable let Java decide which attempt is better scored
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

    // score as percentage
    public int getPercentage() {
        if (totalQuestions == 0) {
            return 0;
        }
        return score * 100 / totalQuestions;
    }

    // compares two scores as percentage, picks better one 
    @Override
    public int compareTo(QuizAttempt other) {
        return Integer.compare(this.getPercentage(), other.getPercentage());
    }

    @Override
    public String toString() {
        String day = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return playerName + " - " + topic + " - " + score + "/" + totalQuestions
                + " (" + getPercentage() + "%) - " + day;
    }
}