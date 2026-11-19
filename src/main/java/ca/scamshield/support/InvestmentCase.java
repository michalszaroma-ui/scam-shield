package ca.scamshield.support;

/**
 *
 * @author catherine
 */

public class InvestmentCase extends SupportCase{
    private String investmentPlatform;
    private double amountLost;
    
    public InvestmentCase(String caseId, String description,String websiteUrl,double amountPaid){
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
    
     @Override
    public String toFileString() {
        return "Investment | " + caseId + " | " + description + " | "
                + resolved + " | " + investmentPlatform + " | " + amountLost;
    }       
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Phishing"
                + "\nInvestmentPlatform: "+ investmentPlatform
                + "\nAmountLost:EUR "+ amountLost
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  
