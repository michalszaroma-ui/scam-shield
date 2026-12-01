
package ca.scamshield.support;
import java.io.Serializable;
/**
 *
 * @author catherine
 */public abstract class SupportCase implements Serializable{
    
    private static final long serialVersionUID=1L;
    protected String caseId; 
    protected String description;
    protected boolean resolved;
    
    public SupportCase(String caseId,String description){
        this.caseId=caseId;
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
    //Each concrete case class provides advice for its own scam type
    public abstract String getRecoveryAdvice();
    
    
    
    @Override
    public String toString(){
        return "Case ID:"+ caseId
                +"\nDescription: "+ description
                +"\nStatus: "+ (resolved ? "Resolved" : "Open");
  
        
    }
}
