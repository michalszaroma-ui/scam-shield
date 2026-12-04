


/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 *Description:Stores the support and recovery cases and handles saving and loading them between app sessions
  */

package ca.scamshield.support;

import java.io.*;
import java.util.ArrayList;

public class CaseList {
    //One list can store different types of SupportCase objects
    private ArrayList<SupportCase>cases;
    
  
    
    public CaseList(){
        cases=new ArrayList<>();
    }
    //Allow adding a case is its caseId is not already used
    public void addCase(SupportCase supportCase){
        if(supportCase != null
            && findById(supportCase.getCaseId())==null){
         
        cases.add(supportCase);
        }
    }
    //Find a case using its ID
    public SupportCase findById(String caseId){
        for(SupportCase supportCase : cases){
            if(supportCase.getCaseId().equals(caseId)){
                return supportCase;
            }
        }
        return null;
    }
    //Remove case using the caseId
    public boolean removeCase(String caseId){
        SupportCase supportCase=findById(caseId);
        
        if(supportCase == null){
            return false;
        }
        cases.remove(supportCase);
        return true;
    }
    //Return a copy so callers cannot add to or remove from the internal list 
    public ArrayList<SupportCase>getAllCases(){
            return new ArrayList<>(cases);
        }
    //Mark a case as resolved          
    public boolean markCaseResolved(String caseId){
        SupportCase supportCase = findById(caseId);
        
        if(supportCase == null){
            return false;
        }
        supportCase.markResolved();
        return true;
    }
    //Save the entire ArrayList to a file
    public void saveToFile() throws IOException{
        try(ObjectOutputStream output=new ObjectOutputStream(new FileOutputStream("support-cases-v2.dat"))){         
             
            output.writeObject(cases);
        }
    }
    //Load all saved cases from file
    public void loadFromFile() throws IOException {
        File file=new File("support-cases-v2.dat");
        
        if(!file.exists()){
            return;
        }
        try(ObjectInputStream input=new ObjectInputStream(new FileInputStream(file))){
            cases=(ArrayList<SupportCase>)input.readObject();
        }catch(ClassNotFoundException e){
            throw new IOException("Could not load cases.", e);
        }
    }
}
    
    
        


