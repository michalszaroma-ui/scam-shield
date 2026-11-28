package ca.scamshield.support;

/**
 *Represents a scam case where someone pretend to represent an organisation 
 * Records the organisation they claimed to represent and how they made contact
 * @author catherine
 */

public class ImpersonationCase extends SupportCase{
    private static final long serialVersionUID=1L;
    private String organisationClaimed;
    private String contactMethod;
    
    public ImpersonationCase(String caseId, String description,String organisationClaimed,String contactMethod){
        super(caseId,description);
        //Remove leading and trailing spaces from the organisation name
        this.organisationClaimed=organisationClaimed.trim();
        this.contactMethod=contactMethod;
    }
    
   

    @Override
    public String getRecoveryAdvice() {
        return "Stop the conversation and contact the real organisation "
                + "using independently verified contact details."
                + "Keep messages and do not share passwords and security codes. ";
             
    }
    
     //Add the impersonation details and recovery advice to the shared case details 
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Romance"
                + "\nOrganisationClaimed: "+ organisationClaimed
                + "\nContact Method: "+ contactMethod
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}