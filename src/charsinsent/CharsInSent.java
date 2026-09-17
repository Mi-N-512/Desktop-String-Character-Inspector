/*Contributor 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package charsinsent;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class CharsInSent {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        String sent = JOptionPane.showInputDialog("Type in any word and <enter>  ");
        int count = sent.length();
        System.out.println("The number of letters is " + count);
        System.out.println("The first letter is " + sent.charAt(0));
        System.out.println("The 5th letter is " + sent.charAt(4));
        
        System.out.println();
        int num = sent.length();
        System.out.println("The last character is " + sent.charAt(num));
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
