

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Base class for all victim support cases.Stores the case ID, description and status.
 */
package ca.scamshield.support;

import java.io.Serializable;

public abstract class SupportCase implements Serializable{
    
      //Identifies this class version when saving and loading case objects
    private static final long serialVersionUID=1L;
    
    //The iD used to find this case
    protected String caseId; 
    
    //The user's desription of what happened
    protected String description;
    
    //False means the case is open and true means it is resolved
    protected boolean resolved;
    
    //Set up the information common to every new support case
    public SupportCase(String caseId,String description){
        this.caseId=caseId;
        
        //Remove extra spaces from the start and end of the description
        this.description=description.trim();
        
        //Every new case starts with an open status
        this.resolved=false;
    }
    
    public String getCaseId(){
        return caseId;
    }
    public String getDescription(){
        return description;
    }
    public boolean isResolved(){
        return resolved;
    }
    public void markResolved(){
        resolved=true;
    }
    //Each subclass provides recover advice for its own scam type
    public abstract String getRecoveryAdvice();
      
    //Show the case ID,description and status 
    @Override
    public String toString(){
        return "Case ID:"+ caseId
                +"\nDescription: "+ description
                +"\nStatus: "+ (resolved ? "Resolved" : "Open");
  
        
    }
}
