/*
 * ReportList.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * Keeps every ScamReport in an ArrayList and provides add, display, search
 * and delete, plus saving to and loading from a text file.
 */
package ca.scamshield.reports;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ReportList {

    private static final String FILE_NAME = "reports.txt";
    private ArrayList<ScamReport> reports;

    public ReportList() {
        reports = new ArrayList<>();
    }

    // ---------- ADD ----------
    public void addReport(ScamReport r) {
        reports.add(r);
    }

    /** Next free ID, e.g. R001, R002 ... (one more than the highest ID already used). */
    public String nextReportId() {
        int highest = 0;
        for (ScamReport r : reports) {
            try {
                int number = Integer.parseInt(r.getReportId().substring(1));
                if (number > highest) {
                    highest = number;
                }
            } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                // an ID that is not in the form R001 is skipped instead of crashing the app
            }
        }
        return String.format("R%03d", highest + 1);
    }

    // ---------- DISPLAY ----------
    public ArrayList<ScamReport> getAllReports() {
        return reports;
    }

    // ---------- SEARCH ----------
    public ArrayList<ScamReport> searchByType(String type) {
        ArrayList<ScamReport> found = new ArrayList<>();
        for (ScamReport r : reports) {
            if (r.getType().equalsIgnoreCase(type)) {
                found.add(r);
            }
        }
        return found;
    }

    public ArrayList<ScamReport> searchByKeyword(String keyword) {
        ArrayList<ScamReport> found = new ArrayList<>();
        String word = keyword.toLowerCase();
        for (ScamReport r : reports) {
            if (r.toFileString().toLowerCase().contains(word)) {
                found.add(r);
            }
        }
        return found;
    }

    /** Finds one report by its ID, or returns null if there is none. */
    public ScamReport findById(String reportId) {
        for (ScamReport r : reports) {
            if (r.getReportId().equalsIgnoreCase(reportId)) {
                return r;
            }
        }
        return null;
    }

    /** How many reports have a High risk level (used for the summary on the menu). */
    public int countHighRisk() {
        int count = 0;
        for (ScamReport r : reports) {
            if (r.getRiskLevel().equals("High")) {
                count++;
            }
        }
        return count;
    }

    // ---------- DELETE ----------
    public boolean removeReport(String reportId) {
        for (int i = 0; i < reports.size(); i++) {
            if (reports.get(i).getReportId().equals(reportId)) {
                reports.remove(i);
                return true;
            }
        }
        return false;
    }

    // ---------- FILE WRITING ----------
    public void saveToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (ScamReport r : reports) {
                out.println(r.toFileString());      // uses the Saveable interface
            }
        } catch (IOException e) {
            System.out.println("Could not save reports: " + e.getMessage());
        }
    }

    // ---------- FILE READING ----------
    public void loadFromFile() {
        reports.clear();
        try (BufferedReader in = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split("\\|", -1);   // -1 keeps empty fields
                if (p.length < 8) {
                    continue;                           // skip broken lines
                }
                switch (p[0]) {
                    case "Phishing email":
                        reports.add(new PhishingReport(p[1], p[2], p[3], p[4], p[5], p[6], p[7]));
                        break;
                    case "Phone scam":
                        reports.add(new PhoneScamReport(p[1], p[2], p[3], p[4], p[5], p[6], p[7]));
                        break;
                    case "Fake website":
                        reports.add(new FakeWebsiteReport(p[1], p[2], p[3], p[4], p[5], p[6],
                                Boolean.parseBoolean(p[7])));
                        break;
                    default:
                        break;
                }
            }
        } catch (IOException e) {
            // First time the app runs there is no file yet: start with an empty list
        }
    }
}
