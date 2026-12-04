/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Represents a suspected phishing case and records the sender's address and the suspicious link from link  from the message
 */
package ca.scamshield.support;


public class PhishingCase extends SupportCase{
    
    //Identifies this class version when saving and loading case objects
    private static final long serialVersionUID=1L;
    
    private String senderAddress;
    private String suspiciousLink;
    
    public PhishingCase(String caseId, String description,String senderAddress,String suspiciousLink){
        super(caseId,description);
     
        this.senderAddress=senderAddress.trim();
        this.suspiciousLink=suspiciousLink.trim();
    }
    
    public String getSenderAddress(){
        return senderAddress;
    }
    public String isSenderAddress(){
        return senderAddress;
    }
   
    //Give recovery advice to the suspected phishing case scam
    @Override
    public String getRecoveryAdvice() {
        return "Do not reply or open the suspicious link. "
                + "Report the message and change any passwords "
                + "you entered through the link. ";
             
    }
     //Adding the sender address, suspicious link, and  advice to the shared case details   
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Phishing"
                + "\nSender Address: "+ senderAddress
                + "\nSuspicious Link: "+ suspiciousLink
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}

    

