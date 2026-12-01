package ca.scamshield.support;

/**
 *Represents a suspected romance scam and records how much money was lost and how the payment was made
 * @author catherine
 */

public class RomanceCase extends SupportCase{
    private static final long serialVersionUID=1L;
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
    //Add the payment details and recovery advice to the shared case details
         
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nPaymentMethod: "+ paymentMethod
                + "\nAmountLost:EUR "+ amountLost
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  