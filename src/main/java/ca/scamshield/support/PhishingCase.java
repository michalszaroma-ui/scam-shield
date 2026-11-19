/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.scamshield.support;

/**
 *
 * @author catherine
 */

public class PhishingCase extends SupportCase{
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
    
     @Override
    public String toFileString() {
        return "Phishing | " + caseId + " | " + description + " | "
                + resolved + " | " + senderAddress + " | " + suspiciousLink;
    }       
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Phishing"
                + "\nSender Address: "+ senderAddress
                + "\nSuspicious Link: "+ suspiciousLink
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}

    

