
package ca.scamshield.support;

/**
 *Represents a scam case where the user lost money.
 * Records the amount lost and how the payment was made
 * @author catherine
 */
    
public class FinancialLossCase extends SupportCase{
    
    private static final long serialVersionUID=1L;
    
    private double amountLost;
    private String paymentMethod;
    
    public FinancialLossCase(String caseId,String description,double amountLost,String paymentMethod){
        super(caseId,description);
        this.amountLost=amountLost;
        this.paymentMethod=paymentMethod.trim();
    }
    public double getAmountLost(){
        return amountLost;
    }
    public String getPaymentMethod(){
        return paymentMethod;
    }

    @Override
    public String getRecoveryAdvice() {
        return "Contact your payment provider to report the transaction"
                + "and ask about recovery options. Keep payment records "
                + "and copies of messages as evidence.";
    }
    //Add the payment details and recovery advice and recovery advice to the shared case details
    @Override
    public String toString() {
        return super.toString() 
                + "\nCase Type: Financial Loss"
                + "\nAmount Lost:EUR " + amountLost
                + "\nPayment Method: " + paymentMethod
                + "\nRecovery Advice: " + getRecoveryAdvice();
    }             
    
}
