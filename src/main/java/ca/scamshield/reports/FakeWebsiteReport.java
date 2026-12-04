/*
 * FakeWebsiteReport.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * A fake shopping or login website: stores its address and whether money was paid.
 * Inherits the shared details from ScamReport.
 */
package ca.scamshield.reports;

public class FakeWebsiteReport extends ScamReport {

    private String websiteUrl;
    private boolean moneyPaid;

    public FakeWebsiteReport(String reportId, String reporterName, String dateReported,
                             String description, String contactMethod,
                             String websiteUrl, boolean moneyPaid) {
        super(reportId, reporterName, dateReported, description, contactMethod);  // parent sets shared details
        this.websiteUrl = websiteUrl;
        this.moneyPaid = moneyPaid;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public boolean isMoneyPaid() {
        return moneyPaid;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public void setMoneyPaid(boolean moneyPaid) {
        this.moneyPaid = moneyPaid;
    }

    /** If someone already lost money, it is the most serious case. */
    @Override
    public String getRiskLevel() {
        return moneyPaid ? "High" : "Medium";
    }

    @Override
    public String getType() {
        return "Fake website";
    }

    @Override
    public String getExtraDetails() {
        return "Website: " + websiteUrl + "\nMoney paid: " + (moneyPaid ? "Yes" : "No");
    }

    @Override
    public String toFileString() {
        return commonFileFields() + "|" + websiteUrl + "|" + moneyPaid;
    }
}
