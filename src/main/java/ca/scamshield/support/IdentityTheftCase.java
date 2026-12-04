


/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Represents a suspected identity theft case and records the type of identity document involved
  */

package ca.scamshield.support;

public class IdentityTheftCase extends SupportCase{
    
    //Identifies the class version when saving and loading cases
    private static final long serialVersionUID=1L;
    
    private String documentType;
    
    // Set up shared case details and store document type involved
    public IdentityTheftCase(String caseId,String description,String documentType){
        super(caseId,description);
        this.documentType=documentType;
    }
    public String getDocumentType(){
        return documentType;
    }
    //Give recovery advice specific to suspected identity theft
    @Override
    public String getRecoveryAdvice(){
        return "Report the suspected misuse to the organisation "
                + "that issued your document. Keep copies of "
                + "suspicious messages and records of the incident.";
    }
    //Add the document type and recovery advice to the shared case details
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Identity Theft"
                + "\nDocument Type: "+ documentType
                + "\nRecovery Advice: " + getRecoveryAdvice();
    }
    
}
