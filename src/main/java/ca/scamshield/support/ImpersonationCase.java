package ca.scamshield.support;

/**
 *
 * @author catherine
 */

public class ImpersonationCase extends SupportCase{
    private String organisationClaimed;
    private String contactMethod;
    
    public ImpersonationCase(String caseId, String description,String organisationClaimed,String contactMethod){
        super(caseId,description);
     
        this.organisationClaimed=organisationClaimed.trim();
        this.contactMethod=contactMethod;
    }
    
   

    @Override
    public String getRecoveryAdvice() {
        return "Stop the conversation and contact the real organisation "
                + "using independently verified contact details."
                + "Keep messages and do not share passwords and security codes. ";
             
    }
    
     @Override
    public String toFileString() {
        return "Impersonation | " + caseId + " | " + description + " | "
                + resolved + " | " + organisationClaimed + " | " + contactMethod;
    }       
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nOrganisationClaimed: "+ organisationClaimed
                + "\nContact Method: "+ contactMethod
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}