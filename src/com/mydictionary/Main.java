/**
 *  Java program to demonstrate Dictionary class.
 */
package com.mydictionary;

import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;

/**
 *  Main class.
 */
public class Main {

    // Main method to start java program.
    public static void main(String[] args) {

        // Creating Dictionary object.
        Dictionary myDictionary = new Hashtable();

        // Adding elements to myDictionary.
        myDictionary.put("Buch", "Book");
        myDictionary.put("Heft", "Notebook");
        myDictionary.put("Kugelschreiber", "Pen");
        myDictionary.put("Bleistift", "Pensil");
        myDictionary.put("Gummi", "Eraser");

        // Printing elements of myDictionary to console.
        for (Enumeration enumaration = myDictionary.keys(); enumaration.hasMoreElements(); ) {

            String key = enumaration.nextElement().toString();
            System.out.println(key + " = " + myDictionary.get(key));

        }
    }
}