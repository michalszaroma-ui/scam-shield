/*
 * Project: ScamShield
 * Section: Victim Support
 * @author Catherine Wanjiru Njaro
 * Student ID:25113674
 *Description:Draw a Dotted background 
 */
 
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class SupportDottedPanel extends JPanel{
    public SupportDottedPanel(){
        //Add padding around the inside edges of the panel
        setBorder(BorderFactory.createEmptyBorder(14,24,10,24));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        //Paint the panel background beforedrawing the dots
        super.paintComponent(g); 
        g.setColor(ScamShieldStyle.DOTS);
        
        //Draw a grid of small dots spaced 18 pixel apart
        for(int y=9;y < getHeight(); y +=18){
            for(int x=9; x < getWidth(); x +=18){
                g.fillOval(x -1, y -1, 3, 3);
            }
        }
    }
    
}
