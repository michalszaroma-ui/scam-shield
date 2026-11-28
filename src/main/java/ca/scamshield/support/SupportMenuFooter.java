/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.scamshield.support;

import ca.scamshield.ScamShieldStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;

/**
 *
 * @author catherine
 */
public class SupportMenuFooter extends JLabel{
    public SupportMenuFooter(){
        setLayout(new BorderLayout());
        add(ScamShieldStyle.createFooter("Victim Support","Support Menu"),
               BorderLayout.CENTER);
        
    }

    @Override
    public Dimension getPreferredSize() {
        return super.getPreferredSize(); 
    }
}
  

