/*
 *  ScoreHistory.java
 *
 *  Rev 2
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield.quiz;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;

/*
 *  holds all finished attempts in ArrayList and saves them to scores.dat
 *  works the same way as QuestionBank, just for scores
 */
public class ScoreHistory {

    private ArrayList<QuizAttempt> attempts;
    private File file;

    // load old scores straight away, so the history is there when you open the screen
    public ScoreHistory() {
        attempts = new ArrayList<>();
        file = new File("scores.dat");
        loadFromFile();
    }

    // called at the end of a quiz, saves right away
    public void addAttempt(QuizAttempt attempt) {
        attempts.add(attempt);
        saveToFile();
    }

    public ArrayList<QuizAttempt> getAllAttempts() {
        return attempts;
    }

    // attempts whose name contains search text, ignoring capitals
    // both made lowercase so "mic" finds "Michal"
    public ArrayList<QuizAttempt> searchByName(String name) {
        ArrayList<QuizAttempt> results = new ArrayList<>();
        for (QuizAttempt a : attempts) {
            if (a.getPlayerName().toLowerCase().contains(name.toLowerCase())) {
                results.add(a);
            }
        }
        return results;
    }

    // best score so far or null if no one has taken the quiz yet
    public QuizAttempt getBestScore() {
        if (attempts.isEmpty()) {
            return null;
        }
        return Collections.max(attempts);    // uses compareTo() from QuizAttempt
    }

    // writes the whole ArrayList to the file in one go
    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(attempts);
        } catch (IOException e) {
            System.out.println("Could not save scores: " + e.getMessage());
        }
    }

    // reads the ArrayList back, the cast is why @SuppressWarnings is there
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        if (!file.exists()) {
            return;     // first run, nothing saved yet
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            attempts = (ArrayList<QuizAttempt>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load scores: " + e.getMessage());
        }
    }
}