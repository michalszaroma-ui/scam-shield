/**
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Create a footer in OpenCase
 */
package ca.scamshield.support;
import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;
      

public class OpenCaseHeader extends JLabel{
    public OpenCaseHeader(){
        setLayout(new BorderLayout());
         //Centre the shared ScamShield header
        add(ScamShieldStyle.createHeader("Victim Support","Open a Case",
                "Select the case type and complete the relevant fields"), BorderLayout.CENTER);
        
    }
    //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
    
}
