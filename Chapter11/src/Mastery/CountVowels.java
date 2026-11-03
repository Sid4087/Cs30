/*
Program: CountVowels.java          Last Date of this Revision: 10/27/2026

Purpose: Count how many vowels there are in the file countVowels.txt

Author: Saeid Abdalla

School: CHHS

Course: CSE2130 - File Structures & Exception Handling
*/
package Mastery;

import java.io.*;
import java.util.Scanner;

public class CountVowels 
{

   public static void main(String[] args) 
   {
       File textFile;
       FileReader in;
       BufferedReader readFile;
       String fileName;
       String lineInFile, lowercaseText;
       int vowelSum = 0;
       Scanner input = new Scanner(System.in);
       
       /* prompt the user for the name of the file */
       System.out.print("Enter the file name: ");
       fileName = input.nextLine();

       /* count the vowels in the file */
       try 
       {
           // new File object required
           textFile = new File(fileName);
           // new File reader object required
           in = new FileReader(textFile);
           // new BufferedReader object required
           readFile = new BufferedReader(in);

           // read the lines from the file
           while ((lineInFile = readFile.readLine()) != null) 
           {
               // as lines are read convert them to lower case
               lowercaseText = lineInFile.toLowerCase();
               
               // iterate through the lower case text using the String class 
               for (int i = 0; i < lowercaseText.length(); i++) 
               {
                   char ch = lowercaseText.charAt(i);
                   
                   // check if each character traversed is a vowel
                   if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') 
                   {
                       // update total vowels
                       vowelSum++;
                   }
               }
           }
           
           // user wants to know the number of vowels inside the file
           System.out.println("Total vowels in the file: " + vowelSum);

           // close BufferedReader object
           readFile.close();
           // close FileReader object
           in.close();
       } 
       catch (FileNotFoundException e) 
       {
           System.out.println("File could not be found.");
           System.err.println("FileNotFoundException: " + e.getMessage());
       } 
       catch (IOException e) 
       {
           System.out.println("Problem with input/output.");
           System.err.println("IOException: " + e.getMessage());
       }
   }
}

/* Screen Dump

Enter the file name: ../Chapter11/src/Mastery/countVowels.txt
Total vowels in the file: 19

 */
