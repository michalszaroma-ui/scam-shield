/*
 * Scam Shield - SDG 16
 * Shared interface used by the Scam Reports section
 * Author: Ines Khabkhabi (x25116169)
 */
package ca.scamshield;

/**
 * Any class that can be saved to a text file implements this interface.
 */
public interface Saveable {

    // Returns one line of text that represents the object in the file
    String toFileString();
}