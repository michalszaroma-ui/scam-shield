/*
 *  Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Create a footer in ViewCaseHeader
 */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;



  public class ViewCaseHeader extends JLabel{
    public ViewCaseHeader(){
        setLayout(new BorderLayout());
          //Centre the shared ScamShield header
        add(ScamShieldStyle.createHeader("Victim Support","View Cases",
                "Select the case type and complete the relevant fields"), BorderLayout.CENTER);
        
    }
     //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
    
}
  
