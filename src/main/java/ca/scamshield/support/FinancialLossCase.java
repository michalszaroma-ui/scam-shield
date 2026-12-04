


/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Represents a scam case where the user lost money.
 * Records the amount lost and how the payment was made
 */
package ca.scamshield.support;

public class FinancialLossCase extends SupportCase{
    //Identifies the class version when saving and loading cases
    private static final long serialVersionUID=1L;
    
    private double amountLost;
    private String paymentMethod;
    
    public FinancialLossCase(String caseId,String description,double amountLost,String paymentMethod){
        //Pass shared case details to the parent class
        super(caseId,description);
        this.amountLost=amountLost;
        //Remove extra spaces from the start and end of the payment method
        this.paymentMethod=paymentMethod.trim();
    }
    public double getAmountLost(){
        return amountLost;
    }
    public String getPaymentMethod(){
        return paymentMethod;
    }
//Explain how to report the payment and keep evidence
    @Override
    public String getRecoveryAdvice() {
        return "Contact your payment provider to report the transaction"
                + "and ask about recovery options. Keep payment records "
                + "and copies of messages as evidence.";
    }
    //Add the amount lost,payment details and recovery advice to the shared case details
    @Override
    public String toString() {
        return super.toString() 
                + "\nCase Type: Financial Loss"
                + "\nAmount Lost:EUR " + amountLost
                + "\nPayment Method: " + paymentMethod
                + "\nRecovery Advice: " + getRecoveryAdvice();
    }             
    
}
