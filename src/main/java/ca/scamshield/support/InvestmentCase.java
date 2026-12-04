

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 *Description:Represents an investment scam case and records the platform used and the amount of money lost
 */
package ca.scamshield.support;

public class InvestmentCase extends SupportCase{
    
    //Identifies the class version when saving and loading cases
    private static final long serialVersionUID=1L;
    
    private String investmentPlatform;
    private double amountPaid;
    
    public InvestmentCase(String caseId, String description,String investmentPlatform,double amountPaid){
        super(caseId,description);
        //Remove extra spaces from start and end in the investment platform name
        this.investmentPlatform=investmentPlatform.trim();
        this.amountPaid=amountPaid;
    }
    
   
    //Give recovery advice to  to suspected investment scam
    @Override
    public String getRecoveryAdvice() {
        return "Stop sending money and contact your payment provider. "
                + "Keep records and messages "
                + "Be cautious of anyone charging fees to recover your money. ";
             
    }
    
    //Add the investment details and recovery advice to the shared case details 
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Investment Case"
                + "\nInvestmentPlatform: "+ investmentPlatform
                + "\nAmountPaid:EUR "+ amountPaid
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  
