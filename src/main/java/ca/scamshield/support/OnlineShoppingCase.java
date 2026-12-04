

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Representing online shopping scam case and record the website and amount paid
 */
package ca.scamshield.support;

public class OnlineShoppingCase extends SupportCase{
    
     //Identifies this class version when saving and loading case objects
    private static final long serialVersionUID=1L;
    
    private String websiteUrl;
    private double amountPaid;
    
    public OnlineShoppingCase(String caseId, String description,String websiteUrl,double amountPaid){
        super(caseId,description);
        
        //Remove extra spaces from start and end in the website URL
        this.websiteUrl=websiteUrl.trim();
        this.amountPaid=amountPaid;
    }

   //Give recovery advice to the suspected online shopping scam
    @Override
    public String getRecoveryAdvice() {
        return "Contact your payment provider about the payment. "
                + "Keep receipts and messages, and report "
                + "the seller through the shopping platform. ";
             
    }
    //Add website ,amount paid and recovery advice to the shared case details
      
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Online Shopping Case"
                + "\nWebsite: "+ websiteUrl
                + "\nAmountPaid: EUR"+ amountPaid
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
  

