/*
 *  ScamShield.java
 *
 *  Rev 4
 *
 *  27/11/2026
 *
 *  @author Michal Szaroma, 24334511
 */
package ca.scamshield;

/*
 *  main class - this is where the app starts
 *  it only sets one style thing and opens the main menu
 */
public class ScamShield {

    public static void main(String[] args) {
        // stop Java's default Metal style showing all text in bold
        javax.swing.UIManager.put("swing.boldMetal", Boolean.FALSE);

        // open the main menu, from there the user picks a section
        new MainMenuFrame().setVisible(true);
    }
}
