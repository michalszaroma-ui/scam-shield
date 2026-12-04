

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Represents a suspected job scam and records the company name
 * and any money paid by user 
 */
package ca.scamshield.support;

public class JobScamCase extends SupportCase{
    
    //Identifies the class version when saving and loading cases
    private static final long serialVersionUID=1L;
    
    private String companyName;
    private double amountPaid;
    
    public JobScamCase(String caseId, String description,String companyName,double amountPaid){
        super(caseId,description);
     //Remove spaces from start and end of the companyName
        this.companyName=companyName.trim();
        this.amountPaid=amountPaid;
    }
    
   
    //Give recovery advice to the suspected Job scam
    @Override
    public String getRecoveryAdvice() {
        return "Stop contact with the suspected scammer. "
                + "Keep the job advert and messages, report the advert, "
                + "and contact your payment provider if you paid money. ";
             
    }
    //Job scam details and recovery advice to the shared case details
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Job Scam"
                + "\nPaymentMethod: "+ companyName
                + "\nAmountLost:EUR "+ amountPaid
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}