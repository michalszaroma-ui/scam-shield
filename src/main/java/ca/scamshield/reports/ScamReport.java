/*
 * ScamReport.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * Abstract parent class for every scam report. Holds the details that all
 * reports share. Each type of report (phishing, phone, fake website) is a
 * subclass that adds its own details and decides its own risk level.
 * Implements the Saveable interface so every report can be written to a file.
 */
package ca.scamshield.reports;

import ca.scamshield.Saveable;

public abstract class ScamReport implements Saveable {

    // protected: the subclasses can use these directly (# in the class diagram)
    protected String reportId;
    protected String reporterName;
    protected String dateReported;
    protected String description;
    protected String contactMethod;

    /** Constructor: sets the details that every report has. */
    public ScamReport(String reportId, String reporterName, String dateReported,
                      String description, String contactMethod) {
        this.reportId = reportId;
        this.reporterName = reporterName;
        this.dateReported = dateReported;
        this.description = description;
        this.contactMethod = contactMethod;
    }

    // ---------- getters ----------
    public String getReportId() {
        return reportId;
    }

    public String getReporterName() {
        return reporterName;
    }

    public String getDateReported() {
        return dateReported;
    }

    public String getDescription() {
        return description;
    }

    public String getContactMethod() {
        return contactMethod;
    }

    // ---------- setters ----------
    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public void setDateReported(String dateReported) {
        this.dateReported = dateReported;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setContactMethod(String contactMethod) {
        this.contactMethod = contactMethod;
    }

    // ---------- abstract methods: every subclass MUST give its own version (polymorphism) ----------

    /** "High" or "Medium", decided differently by each type of report. */
    public abstract String getRiskLevel();

    /** The type of scam, e.g. "Phishing email". */
    public abstract String getType();

    /** The details that only this type of report has (e.g. the sender's email). */
    public abstract String getExtraDetails();

    /** Every detail of the report, written out for the "View Details" window. */
    public String getDetails() {
        return "Report ID: " + reportId
                + "\nType: " + getType()
                + "\nRisk level: " + getRiskLevel()
                + "\nReported by: " + reporterName
                + "\nDate: " + dateReported
                + "\nContacted by: " + contactMethod
                + "\nDescription: " + description
                + "\n" + getExtraDetails();
    }

    /** The shared part of one line in the file. Subclasses add their own fields after it. */
    protected String commonFileFields() {
        return getType() + "|" + reportId + "|" + reporterName + "|" + dateReported
                + "|" + description + "|" + contactMethod;
    }

    @Override
    public String toString() {
        return reportId + " - " + getType() + " (" + dateReported + ") - risk: " + getRiskLevel();
    }
}
