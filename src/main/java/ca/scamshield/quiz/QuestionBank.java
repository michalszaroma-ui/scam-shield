/*
 *  QuestionBank.java
 *
 *  Rev 1
 *
 *  25/11/2026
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

/**
 *
 * Holds all quiz questions in ArrayList and saves them to the file Questions
 * added by admin are saved and available after reopening the app
 *
 */
public class QuestionBank {

    private ArrayList<Question> questions;
    private File file;

    public QuestionBank() {
        questions = new ArrayList<>();
        file = new File("questions.dat");
        loadFromFile();

        // first time the app runs there is no file yet, so start with some questions
        if (questions.isEmpty()) {
            addSampleQuestions();
            saveToFile();
        }
    }

    // add / display / search / delete 
    public void addQuestion(Question q) {
        questions.add(q);
        saveToFile();
    }

    // deletes question by its number in the list, returns false if the number is wrong
    public boolean removeQuestion(int number) {
        if (number < 1 || number > questions.size()) {
            return false;
        }
        questions.remove(number - 1);
        saveToFile();
        return true;
    }

    // questions for one topic, or all of them when you choose "All"
    public ArrayList<Question> searchByTopic(String topic) {
        ArrayList<Question> results = new ArrayList<>();
        for (Question q : questions) {
            if (topic.equals("All") || q.getTopic().equalsIgnoreCase(topic)) {
                results.add(q);
            }
        }
        return results;
    }

    public ArrayList<Question> getAllQuestions() {
        return questions;
    }

    // number shown next to a question in the list, so it matches removeQuestion()
    public int getNumber(Question q) {
        return questions.indexOf(q) + 1;
    }

    //  file reading and writing 
    // writes ArrayList to the file 
    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(questions);
        } catch (IOException e) {
            System.out.println("Could not save questions: " + e.getMessage());
        }
    }

    // reads ArrayList from the file, if the file exists
    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            questions = (ArrayList<Question>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load questions: " + e.getMessage());
        }
    }

    // questions
    private void addSampleQuestions() {
        questions.add(new MultipleChoiceQuestion(
                "An email asks you to confirm your bank password. What should you do?",
                "Phishing", "Banks never ask for your password by email.",
                new String[]{"Reply with your password", "Click the link to check your account",
                    "Delete it and contact the bank directly", "Forward it to a friend"}, 2));
        questions.add(new TrueFalseQuestion(
                "A link that looks like your bank's website is always safe to click.",
                "Phishing", "Scammers copy real websites. Type the address yourself instead.", false));
        questions.add(new MultipleChoiceQuestion(
                "A caller says your PPS number is suspended and asks you to pay a fee. What is this?",
                "Phone Scams", "Government departments never ask for payment over the phone.",
                new String[]{"A normal government call", "A scam", "A bank security check", "A tax refund"}, 1));
        questions.add(new TrueFalseQuestion(
                "A strong password should be at least 12 characters long.",
                "Passwords", "Longer passwords are much harder to crack.", true));
        questions.add(new MultipleChoiceQuestion(
                "Which of these is a warning sign of a fake shopping website?",
                "Fake Websites", "Prices that are too good to be true are a common trick.",
                new String[]{"Secure padlock and real reviews", "Prices far below every other shop",
                    "A contact phone number", "Payment by card"}, 1));
    }
}
