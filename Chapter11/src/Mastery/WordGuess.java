/*
Program: WordGuess.java          Last Date of this Revision: 10/27/2026

Purpose: Word guessing game that randomly selects a secret 
word from the file words.txt and giving the user each letter they guess until they get the word or quit.

Author: Saeid Abdalla

School: CHHS

Course: CSE2130 - File Structures & Exception Handling
*/
package Mastery;

import java.io.*;
import java.util.Random;
import java.util.Scanner;

public class WordGuess 
{
    public static void main(String[] args) 
    {
        // File setup and variable declarations
        File wordFile = new File("../Chapter11/src/Mastery/words.txt"); 
        FileReader in;
        BufferedReader readFile;
        Random rand = new Random();
        final String FLAG = "!";

        int numWords = 0, wordToGuess;
        String secretWord = "";
        String wordSoFar = "", updatedWord = "";
        String letterGuess = "";
        int numGuesses = 0; 
        Scanner input = new Scanner(System.in);
        
        try 
        {
            // First pass: Read through the file to count how many valid words exist
            in = new FileReader(wordFile);
            readFile = new BufferedReader(in);

            String line = readFile.readLine();
            while (line != null) 
            {
                if (!line.trim().isEmpty()) 
                {
                    numWords++;
                }
                line = readFile.readLine();
            }
            readFile.close();
            in.close();

            // Check if file is empty
            if (numWords <= 0) 
            {
                System.out.println("Error: The file is empty or couldn't be found.");
                return;
            }

            // Second pass: Reopen the file to pick a random line number (word)
            in = new FileReader(wordFile);
            readFile = new BufferedReader(in);

            wordToGuess = rand.nextInt(numWords) + 1;
           
            int currentLine = 0;
            while ((line = readFile.readLine()) != null) 
            {
                if (!line.trim().isEmpty()) 
                {
                    currentLine++;
                    if (currentLine == wordToGuess) 
                    {
                        secretWord = line.trim(); // Store the selected secret word
                        break;
                    }
                }
            }
           
            readFile.close();
            in.close();
            
        } catch (FileNotFoundException e) 
        {
            System.out.println("File could not be found.");
            System.err.println("FileNotFoundException: " + e.getMessage());
            return;
        } catch (IOException e) 
        {
            System.out.println("Problem reading file.");
            System.err.println("IOException: " + e.getMessage());
            return;
        }

        /* Begin the game */
        System.out.println("WordGuess game.\n");

        // Initialize the hidden word display with dashes (-) matching the secret word length
        for (int i = 0; i < secretWord.length(); i++) 
        {
            wordSoFar += "-";
        }
        
        System.out.println("Word to guess: " + wordSoFar);

        /* Allow player to make guesses in a loop */
        do {
            System.out.print("Enter a letter (or '!' to quit): ");
            letterGuess = input.next();

            // Check if user wants to quit using the flag
            if (letterGuess.equals(FLAG)) 
            {
                break;
            }

            // Validate that the user entered only a single character
            if (letterGuess.length() != 1) 
            {
                System.out.println("Please enter only a single letter!\n");
                continue; 
            }

            numGuesses++;

            updatedWord = "";
            boolean foundLetter = false;
            char guessChar = Character.toLowerCase(letterGuess.charAt(0));
            
            // Check each letter of the secret word against the user's guess
            for (int i = 0; i < secretWord.length(); i++) 
            {
                if (Character.toLowerCase(secretWord.charAt(i)) == guessChar) 
                {
                    updatedWord += secretWord.charAt(i); // Keeps original word casing
                    foundLetter = true;
                } 
                else 
                {
                    updatedWord += wordSoFar.charAt(i); // Keeps existing dashed or revealed letters
                }
            }
            
            wordSoFar = updatedWord;

            // Provide feedback on the guess
            if (foundLetter) 
            {
                System.out.println("Good guess!");
            } 
            else 
            {
                System.out.println("Letter not found.");
            }

            System.out.println("Current word: " + wordSoFar + "\n");

        } while (!letterGuess.equals(FLAG) && !wordSoFar.equalsIgnoreCase(secretWord));

        /* Finish game and display final results */
        if (wordSoFar.equalsIgnoreCase(secretWord)) 
        {
            System.out.println("Congratulations! You guessed the word: " + secretWord);
        } 
        else 
        {
            System.out.println("Game ended. The secret word was: " + secretWord);
        }
        System.out.println("Total guesses: " + numGuesses);
        
        input.close();
    }
}