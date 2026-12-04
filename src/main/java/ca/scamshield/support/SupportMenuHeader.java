/*
 *  Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 * description:Create a footer in SupportMenuHeader
 */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;


public class SupportMenuHeader extends JLabel{
    public SupportMenuHeader(){
        setLayout(new BorderLayout());
        //Centre the shared ScamShield header
        add(ScamShieldStyle.createHeader("Victim Support","Support & Recovery",
                "Record a scam incident and get recovery guidance"), BorderLayout.CENTER);
        
    }
    //Use the default preferred size calculated by JLabel
    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
    
}

