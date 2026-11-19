package ca.scamshield.support;

/**
 *
 * @author catherine
 */

public class OnlineShoppingCase extends SupportCase{
    private String websiteUrl;
    private double amountPaid;
    
    public OnlineShoppingCase(String caseId, String description,String websiteUrl,double amountPaid){
        super(caseId,description);
     
        this.websiteUrl=websiteUrl.trim();
        this.amountPaid=amountPaid;
    }

   
    @Override
    public String getRecoveryAdvice() {
        return "Contact your patment provider about the payment. "
                + "Keep receipts and messages, and report "
                + "the seller through the shopping platform. ";
             
    }
    
     @Override
    public String toFileString() {
        return "Phishing | " + caseId + " | " + description + " | "
                + resolved + " | " + websiteUrl + " | " + amountPaid;
    }       
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Phishing"
                + "\nWebsite: "+ websiteUrl
                + "\nAmountPaid: EUR"+ amountPaid
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  

