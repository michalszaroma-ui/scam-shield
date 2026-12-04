

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Represents a scam in which someone pretends to represent an organisation 
 * Records the Organisation they claimed to represent and how they made contact
 */
package ca.scamshield.support;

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
    
   
    //Give recovery advice to the suspected impersonation scam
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
                + "\nCase Type: Impersonation Case"
                + "\nOrganisationClaimed: "+ organisationClaimed
                + "\nContact Method: "+ contactMethod
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}