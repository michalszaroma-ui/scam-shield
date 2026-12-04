

/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description: Representing a hacked account case and track whether the user has regained access to the account
 */
package ca.scamshield.support;

public class AccountHackCase extends SupportCase{
    
    //Identifies this class version when saving and loading case objects
    private static final long serialVersionUID=1L;
    
    private String platformName;
    private boolean accessRestored;
    
    public AccountHackCase(String caseId, String description,String platformName){
        super(caseId,description);
     
        this.platformName=platformName;
        
        //A new case starts with account access still to be recovered
        this.accessRestored=false;
    }
    
    public String getPlatformName(){
        return platformName;
    }
    public boolean isAccessRestored(){
        return accessRestored;
    }
    public void setAccessRestored(boolean accessRestored){
        this.accessRestored=accessRestored;
    }
    //Give recovery advice for a hacked account
    @Override
    public String getRecoveryAdvice() {
        return "use the platform's official account recovery process. "
                + "Once access is restored,change your password, "
                + "review active sessions and enable two factor "
                + "authentication.";
    }
    
    //Add platform,access status and reveryadvice to shared case details  
    @Override
    public String toString() {
        return super.toString()
                + "\nCase Type: Hacked Account"
                + "\nPlatform: "+ platformName
                + "\nAccess Restored: "
                + (accessRestored ? "Yes" : "No")
                + "\nRecovery Advice: " + getRecoveryAdvice(); 
    }
    
   
}
