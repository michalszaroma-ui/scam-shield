/*
 *  QuestionBank.java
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

/*
 *  holds all quiz questions in ArrayList and saves them to questions.dat
 *  questions added by admin are saved and still there after reopening the app
 *
 *  GUI -> QuestionBank -> file, the screens never touch the file themselves
 */
public class QuestionBank {

    private ArrayList<Question> questions;
    private File file;

    // runs every time a screen makes a new QuestionBank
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
    // every change is saved straight away so nothing gets lost
    public void addQuestion(Question q) {
        questions.add(q);
        saveToFile();
    }

    // deletes question by its number in the list, returns false if the number is wrong
    public boolean removeQuestion(int number) {
        if (number < 1 || number > questions.size()) {
            return false;
        }
        questions.remove(number - 1);      // the list counts from 0, the user counts from 1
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

    // file reading and writing
    // writes the whole ArrayList to the file in one go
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
            // readObject() gives back a plain Object, so it's cast to ArrayList<Question>
            questions = (ArrayList<Question>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load questions: " + e.getMessage());
        }
    }

    // starter questions, only used the first time when there's no file yet
    // the number at the end of each multiple choice is the right answer (0 = A, 1 = B...)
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

        // Phishing
        questions.add(new MultipleChoiceQuestion(
                "Which sender address is most likely a phishing email?",
                "Phishing", "Scammers use look-alike addresses with extra words or dashes.",
                new String[]{"support@yourbank.ie", "security@yourbank-verify.com",
                    "noreply@yourbank.ie", "info@yourbank.ie"}, 1));
        questions.add(new TrueFalseQuestion(
                "Phishing emails often try to rush you with urgent warnings.",
                "Phishing", "Urgency stops you thinking carefully, so scammers use it a lot.", true));

        // Phone Scams
        questions.add(new TrueFalseQuestion(
                "It is safe to read out the code your bank just texted you if the caller says they are from the bank.",
                "Phone Scams", "Never share one-time codes. Your bank will never ask for them.", false));
        questions.add(new MultipleChoiceQuestion(
                "A text says a parcel is on hold and asks for a small fee through a link. What should you do?",
                "Phone Scams", "Fake delivery texts are common. Check with the courier directly instead.",
                new String[]{"Pay the fee", "Click the link to check",
                    "Ignore the link and contact the courier directly", "Reply with your address"}, 2));

        // Passwords
        questions.add(new MultipleChoiceQuestion(
                "What is the safest way to manage lots of different passwords?",
                "Passwords", "A password manager lets you use a strong, different password everywhere.",
                new String[]{"Use the same password everywhere", "Write them on a sticky note",
                    "Use a password manager", "Save them in an email to yourself"}, 2));
        questions.add(new TrueFalseQuestion(
                "Turning on two-factor authentication makes your account harder to break into.",
                "Passwords", "Even if someone steals your password, they also need the second step.", true));

        // Fake Websites
        questions.add(new TrueFalseQuestion(
                "A padlock icon in the address bar means a website is genuine.",
                "Fake Websites", "The padlock only means the connection is encrypted. Scam sites can have one too.", false));
        questions.add(new MultipleChoiceQuestion(
                "You find an online shop you have never heard of. What should you check first?",
                "Fake Websites", "Independent reviews show whether other people have been scammed.",
                new String[]{"How many products it sells", "Reviews on other independent websites",
                    "Whether it has nice photos", "If it only accepts bank transfer"}, 1));
    }
}
