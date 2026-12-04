/*
 * PhishingReport.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * A scam that arrived by email: stores the sender's address and the link it contained.
 * Inherits the shared details from ScamReport.
 */
package ca.scamshield.reports;

public class PhishingReport extends ScamReport {

    private String senderEmail;
    private String suspiciousLink;

    public PhishingReport(String reportId, String reporterName, String dateReported,
                          String description, String contactMethod,
                          String senderEmail, String suspiciousLink) {
        super(reportId, reporterName, dateReported, description, contactMethod);  // parent sets shared details
        this.senderEmail = senderEmail;
        this.suspiciousLink = suspiciousLink;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public String getSuspiciousLink() {
        return suspiciousLink;
    }

    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }

    public void setSuspiciousLink(String suspiciousLink) {
        this.suspiciousLink = suspiciousLink;
    }

    /** An email with a link someone could click is more dangerous. */
    @Override
    public String getRiskLevel() {
        return suspiciousLink.isEmpty() ? "Medium" : "High";
    }

    @Override
    public String getType() {
        return "Phishing email";
    }

    @Override
    public String getExtraDetails() {
        return "Sender email: " + senderEmail
                + "\nSuspicious link: " + (suspiciousLink.isEmpty() ? "none" : suspiciousLink);
    }

    @Override
    public String toFileString() {
        return commonFileFields() + "|" + senderEmail + "|" + suspiciousLink;
    }
}
