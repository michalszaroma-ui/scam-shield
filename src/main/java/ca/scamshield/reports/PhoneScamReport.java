/*
 * PhoneScamReport.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * A scam by phone call or text: stores the number and who the caller pretended to be.
 * Inherits the shared details from ScamReport.
 */
package ca.scamshield.reports;

public class PhoneScamReport extends ScamReport {

    private String phoneNumber;
    private String callerClaimedToBe;

    public PhoneScamReport(String reportId, String reporterName, String dateReported,
                           String description, String contactMethod,
                           String phoneNumber, String callerClaimedToBe) {
        super(reportId, reporterName, dateReported, description, contactMethod);  // parent sets shared details
        this.phoneNumber = phoneNumber;
        this.callerClaimedToBe = callerClaimedToBe;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCallerClaimedToBe() {
        return callerClaimedToBe;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCallerClaimedToBe(String callerClaimedToBe) {
        this.callerClaimedToBe = callerClaimedToBe;
    }

    /** Pretending to be a bank, Revenue or the Gardaí is a common high-risk trick. */
    @Override
    public String getRiskLevel() {
        String who = callerClaimedToBe.toLowerCase();
        if (who.contains("bank") || who.contains("revenue") || who.contains("garda")) {
            return "High";
        }
        return "Medium";
    }

    @Override
    public String getType() {
        return "Phone scam";
    }

    @Override
    public String getExtraDetails() {
        return "Phone number: " + phoneNumber
                + "\nCaller claimed to be: " + (callerClaimedToBe.isEmpty() ? "not given" : callerClaimedToBe);
    }

    @Override
    public String toFileString() {
        return commonFileFields() + "|" + phoneNumber + "|" + callerClaimedToBe;
    }
}
