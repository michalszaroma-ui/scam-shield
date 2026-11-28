package ca.scamshield.support;

/**
 *Represents an investment scam case and records the platform used and the amount of money lost
 * 
 * @author catherine
 */

public class InvestmentCase extends SupportCase{
    
    private static final long serialVersionUID=1L;
    
    private String investmentPlatform;
    private double amountLost;
    
    public InvestmentCase(String caseId, String description,String investmentPlatform,double amountPaid){
        super(caseId,description);
     
        this.investmentPlatform=investmentPlatform.trim();
        this.amountLost=amountLost;
    }
    
   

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
                + "\nCase Type: Phishing"
                + "\nInvestmentPlatform: "+ investmentPlatform
                + "\nAmountLost:EUR "+ amountLost
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  
