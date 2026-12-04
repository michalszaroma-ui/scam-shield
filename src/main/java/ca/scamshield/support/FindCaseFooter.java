/*
 * 
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 *Description:Create a footer in FindCaseFrame
 */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;


public class FindCaseFooter extends JLabel{
    public FindCaseFooter(){
        setLayout(new BorderLayout());
          //Centre the shared Scamshield footer 
        add(ScamShieldStyle.createFooter("Victim Support","Find a Case"),
               BorderLayout.CENTER);
        
    }
      //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
}
  

  

