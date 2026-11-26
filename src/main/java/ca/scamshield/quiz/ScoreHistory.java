/*
 *  ScoreHistory.java
 *
 *  Rev 1
 *
 *  26/11/2026
 *
 *  @author Michal Szaroma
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

/**
 * holds all finished attempts in ArrayList
 */
public class ScoreHistory {

    private ArrayList<QuizAttempt> attempts;
    private File file;

    public ScoreHistory() {
        attempts = new ArrayList<>();
        file = new File("scores.dat");
        loadFromFile();
    }

    public void addAttempt(QuizAttempt attempt) {
        attempts.add(attempt);
        saveToFile();
    }

    public ArrayList<QuizAttempt> getAllAttempts() {
        return attempts;
    }

    // attempts whose name contains search text, ignoring capitals
    public ArrayList<QuizAttempt> searchByName(String name) {
        ArrayList<QuizAttempt> results = new ArrayList<>();
        for (QuizAttempt a : attempts) {
            if (a.getPlayerName().toLowerCase().contains(name.toLowerCase())) {
                results.add(a);
            }
        }
        return results;
    }

    // best score so far or null if no one taken the quiz yets
    public QuizAttempt getBestScore() {
        if (attempts.isEmpty()) {
            return null;
        }
        return Collections.max(attempts);    // uses compareTo() from QuizAttempt
    }

    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(attempts);
        } catch (IOException e) {
            System.out.println("Could not save scores: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            attempts = (ArrayList<QuizAttempt>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load scores: " + e.getMessage());
        }
    }
}