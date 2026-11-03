package SkillBuilders;

import java.io.*;
import java.util.Scanner;

public class MyFileP2 
{

	public static void main(String[] args) 
	{
		File textFile;
		String response;
		Scanner input = new Scanner(System.in);
		
		//Create new file
		textFile = new File("C:\\Users\\89186001\\git\\Cs30\\Chapter11\\src\\SkillBuilders\\zzz.txt");
		
		//Check it exists
		
			if(textFile.exists())
			{
				System.out.println("zzz.txt exists.");
			}
			else
			{
				try 
				{
				textFile.createNewFile();
				System.out.println("New file created:");
				}
				
				catch(IOException e)
				{
				System.out.println("File could not be created.");
				System.err.println("IOException: " + e.getMessage());
				}
			
			}
			
			//Delete if user chooses
			System.out.println("Would you like to (K)eep or (D)elete the file?");
			response = input.next();
			
			if(response.equalsIgnoreCase("D"))
			{
				if(textFile.delete())
				{
					System.out.println("File has been deleted.");
				}
			}
			else
			{
				System.out.println("File is kept.");
			}
				
			
		
	}

}
