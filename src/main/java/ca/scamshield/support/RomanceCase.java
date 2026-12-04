

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Represents a suspected romance scam and records how much money was lost and how the payment was made
 */
package ca.scamshield.support;

public class RomanceCase extends SupportCase{
    
     //Identifies this class version when saving and loading case objects
    private static final long serialVersionUID=1L;
    
    private String paymentMethod;
    private double amountLost;
    
    public RomanceCase(String caseId, String description,double amountLost,String paymentMethod){
        super(caseId,description);
            
        this.amountLost=amountLost;
        this.paymentMethod=paymentMethod.trim();
    }
  
    //Give recovery advice for a suspected romance scam
    @Override
    public String getRecoveryAdvice() {
        return "Stop sending money and contact copies of conversations. "
                + "Report the profile to the platform and "
                + "contact your payment provider about payments. ";
             
    }
    //Add the payment method, amount lost and recovery advice to the shared case details
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nPaymentMethod: " + paymentMethod
                + "\nAmountLost:EUR " + amountLost
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  