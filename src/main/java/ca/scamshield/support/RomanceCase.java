package ca.scamshield.support;

/**
 *
 * @author catherine
 */

public class RomanceCase extends SupportCase{
    private String paymentMethod;
    private double amountLost;
    
    public RomanceCase(String caseId, String description,double amountLost,String paymentMethod){
        super(caseId,description);
            
        this.amountLost=amountLost;
        this.paymentMethod=paymentMethod.trim();
    }

    

    @Override
    public String getRecoveryAdvice() {
        return "Stop sending money and contact copies of conversations. "
                + "Report the profile to the platform and "
                + "contact your payment provider about payments. ";
             
    }
    
     @Override
    public String toFileString() {
        return "Investment | " + caseId + " | " + description + " | "
                + resolved + " | " + paymentMethod + " | " + amountLost;
    }       
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nPaymentMethod: "+ paymentMethod
                + "\nAmountLost:EUR "+ amountLost
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  