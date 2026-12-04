/*
 *  Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Create a footer in ViewCaseFooter
  */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;


public class ViewCaseFooter extends JLabel{
    public ViewCaseFooter(){
        setLayout(new BorderLayout());
        //Centre the shared ScamShield header
        add(ScamShieldStyle.createFooter("Victim Support","View Cases"),
               BorderLayout.CENTER);
        
    }
     //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
}
  
