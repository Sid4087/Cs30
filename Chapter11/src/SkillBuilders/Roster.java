package SkillBuilders;

import java.io.*;
import java.util.Scanner;

public class Roster 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the file directory: ");
        String fileName = input.nextLine();
        File stuNameFile = new File(fileName);
        
        System.out.print("How many students: ");
        int numStudents = input.nextInt();
       

        try (PrintWriter writer = new PrintWriter(new FileWriter(stuNameFile)))
        {
            for (int i = 0; i < numStudents; i++)
            {
                System.out.print("Enter student first name: ");
                String firstName = input.next();
                System.out.print("Enter student last name: ");
                String lastName = input.next();
                
                StuName student = new StuName(firstName, lastName);
                
                writer.println(student.getFirstName() + " " + student.getLastName());            
            }
            System.out.println("Data has been written to the file.");
        } 
        catch (IOException e) 
        {
            System.out.println("Problem writing to file.");
            System.err.println("IOException: " + e.getMessage());
            return;
        }

        try (Scanner fileReader = new Scanner(stuNameFile))
        {
            System.out.println("\nReading students from file:");
            while (fileReader.hasNextLine())
            {
                String line = fileReader.nextLine();
                System.out.println(line);
            }
        } 
        catch (FileNotFoundException e) 
        {
            System.out.println("File could not be found.");
            System.err.println("FileNotFoundException: " + e.getMessage());
        }
    }
}