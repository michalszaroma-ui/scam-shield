/**
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * Description:Add create header in FindcaseFrame
 */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;

 public class FindCaseHeader extends JLabel{
    public FindCaseHeader(){
        setLayout(new BorderLayout());
        //centre the shared ScamShield header 
        add(ScamShieldStyle.createHeader("Victim Support","Find a Case",
                "Search, view guidance and manage a case"), BorderLayout.CENTER);
        
    }
    //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
    
}
