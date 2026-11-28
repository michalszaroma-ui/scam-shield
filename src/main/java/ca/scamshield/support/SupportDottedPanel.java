/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.scamshield.support;
import ca.scamshield.ScamShieldStyle;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
/**
 *
 * @author catherine
 */
public class SupportDottedPanel extends JPanel{
    public SupportDottedPanel(){
        setBackground(ScamShieldStyle.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(14,24,10,24));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); 
        g.setColor(ScamShieldStyle.DOTS);
        
        for(int y=9;y < getHeight(); y +=18){
            for(int x=9; x < getWidth(); x +=18){
                g.fillOval(x -1, y -1, 3, 3);
            }
        }
    }
    
}
