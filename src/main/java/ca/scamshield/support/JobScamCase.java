package ca.scamshield.support;

/**
 *Represents a suspected job scam and records the company name
 * and any money paid by user 
 * @author catherine
 */

public class JobScamCase extends SupportCase{
    private static final long serialVersionUID=1L;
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
    //Job scam details and recovery advice to the shared case details
      
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nPaymentMethod: "+ companyName
                + "\nAmountLost:EUR "+ amountPaid
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}