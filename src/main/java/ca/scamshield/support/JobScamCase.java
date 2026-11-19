package ca.scamshield.support;

/**
 *
 * @author catherine
 */

public class JobScamCase extends SupportCase{
    private String companyName;
    private double amountPaid;
    
    public JobScamCase(String caseId, String description,String companyName,double amountPaid){
        super(caseId,description);
     
        this.companyName=companyName.trim();
        this.amountPaid=amountPaid;
    }
    
   

    @Override
    public String getRecoveryAdvice() {
        return "Stop contact with the suspected scammer. "
                + "Keep the job advert and messages, report the advert, "
                + "and contact your payment provider if you paid money. ";
             
    }
    
     @Override
    public String toFileString() {
        return "Job Scam | " + caseId + " | " + description + " | "
                + resolved + " | " + companyName + " | " + amountPaid;
    }       
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nPaymentMethod: "+ companyName
                + "\nAmountLost:EUR "+ amountPaid
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}