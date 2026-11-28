/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.scamshield.support;

/**
 *Represents a suspected phishing case and records the sender's address and the suspicious link from link  from the message
 * @author catherine
 */

public class PhishingCase extends SupportCase{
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

    

