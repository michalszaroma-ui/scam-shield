
 /**
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Create a footer in OpenCaseFrame
 */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;


public class OpenCaseFooter extends JLabel{
    public OpenCaseFooter(){
        setLayout(new BorderLayout());
         //Centre the shared ScamShield footer 
        add(ScamShieldStyle.createFooter("Victim Support","Open a Case"),
               BorderLayout.CENTER);
        
    }
    //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
}
