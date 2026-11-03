/*
Program: StudentSemesterAvg.java          Last Date of this Revision: 10/27/2026

Purpose: A Java Swing GUI application that allows users to input student information and four grades, calculates the semester average, saves the record to a text file, and views past records.

Author: Saeid Abdalla

School: CHHS

Course: CSE2130 - File Structures & Exception Handling
*/
package Mastery;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class StudentSemesterAvg 
{

	private JFrame frame;
	private JTextField txtStuName;
	private JTextField txtGradeLevel;
	private JTextField txtSmstrNumber;
	private JTextField txtGr1;
	private JTextField txtGr2;
	private JTextField txtGr3;
	private JTextField txtGr4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) 
	{
		EventQueue.invokeLater(new Runnable() 
		{
			public void run() 
			{
				try 
				{
					StudentSemesterAvg window = new StudentSemesterAvg();
					window.frame.setVisible(true);
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public StudentSemesterAvg() 
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() 
	{
		// Set up the main application window frame
		frame = new JFrame();
		frame.setBounds(100, 100, 452, 427);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		// Text field for student name with key listener for default text handling
		txtStuName = new JTextField();
		txtStuName.addKeyListener(new KeyAdapter() 
		{
			@Override
			public void keyTyped(KeyEvent e) 
			{
				if(txtStuName.getText().equals("Enter Name"))
				{
					txtStuName.setText("");
				}
			}
		});
		
		txtStuName.setBounds(194, 11, 230, 20);
		panel.add(txtStuName);
		txtStuName.setColumns(10);
		
		// Text fields for academic level and semester details
		txtGradeLevel = new JTextField();
		txtGradeLevel.setColumns(10);
		txtGradeLevel.setBounds(194, 35, 230, 20);
		panel.add(txtGradeLevel);
		
		txtSmstrNumber = new JTextField();
		txtSmstrNumber.setColumns(10);
		txtSmstrNumber.setBounds(194, 59, 230, 20);
		panel.add(txtSmstrNumber);
		
		// Text fields for the four individual grades
		txtGr1 = new JTextField();
		txtGr1.setColumns(10);
		txtGr1.setBounds(194, 84, 230, 20);
		panel.add(txtGr1);
		
		txtGr2 = new JTextField();
		txtGr2.setColumns(10);
		txtGr2.setBounds(194, 108, 230, 20);
		panel.add(txtGr2);
		
		txtGr3 = new JTextField();
		txtGr3.setColumns(10);
		txtGr3.setBounds(194, 132, 230, 20);
		panel.add(txtGr3);
		
		txtGr4 = new JTextField();
		txtGr4.setColumns(10);
		txtGr4.setBounds(194, 156, 230, 20);
		panel.add(txtGr4);
		
		// Labels describing each input field
		JLabel stuName = new JLabel("Student Name:");
		stuName.setBounds(10, 14, 112, 14);
		panel.add(stuName);
		
		JLabel grade2 = new JLabel("Grade 2:");
		grade2.setBounds(10, 111, 112, 14);
		panel.add(grade2);
		
		JLabel grade1 = new JLabel("Grade 1:");
		grade1.setBounds(10, 87, 112, 14);
		panel.add(grade1);
		
		JLabel gradeLevel = new JLabel("Grade Level:");
		gradeLevel.setBounds(10, 38, 112, 14);
		panel.add(gradeLevel);
		
		JLabel smstrNum = new JLabel("Semester Number:");
		smstrNum.setBounds(10, 62, 112, 14);
		panel.add(smstrNum);
		
		JLabel grade3 = new JLabel("Grade 3:");
		grade3.setBounds(10, 135, 112, 14);
		panel.add(grade3);
		
		JLabel grade4 = new JLabel("Grade 4:");
		grade4.setBounds(10, 159, 112, 14);
		panel.add(grade4);
		
		// Label that updates to show the calculated average
		JLabel avg = new JLabel("Average:");
		avg.setBounds(10, 184, 112, 14);
		panel.add(avg);
		
		// Button to read and display contents from the text file
		JButton view = new JButton("View File Contents");
		view.setBounds(211, 354, 150, 23);
		panel.add(view);
		
		// Button to validate inputs, compute average, and append to file
		JButton save = new JButton("Save To Files");
		save.setBounds(80, 354, 121, 23);
		panel.add(save);
		
		// Text area used to show stored file contents or error messages
		JTextArea info = new JTextArea();
		info.setBounds(0, 201, 436, 146);
		panel.add(info);
		
		// ActionListener for saving student data
		save.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				try 
				{
					// 1. Read input text values from UI fields
					String name = txtStuName.getText();
					String gradeLvl = txtGradeLevel.getText();
					String semester = txtSmstrNumber.getText();
					
					// Parse the grade inputs into numerical double values
					double g1 = Double.parseDouble(txtGr1.getText());
					double g2 = Double.parseDouble(txtGr2.getText());
					double g3 = Double.parseDouble(txtGr3.getText());
					double g4 = Double.parseDouble(txtGr4.getText());
					
					// 2. Calculate the semester average
					double average = (g1 + g2 + g3 + g4) / 4.0;
					
					// 3. Save the formatted record to the text file in append mode (true)
					FileWriter writer = new FileWriter("../Chapter11/src/Mastery/studentRecords.txt", true); 
					String Avg = String.format("%.2f", average);
					writer.write("Name: " + name + " Grade Level: " + gradeLvl + "  Semester: " + semester + " Average: " + Avg + "\n");
					writer.close();
					
					// Notify user of success via pop-up dialog
					javax.swing.JOptionPane.showMessageDialog(frame, "Data Saved Successfully!", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);			            			            
			    
					// Update the average label on the GUI with the calculated result
					avg.setText("Average: " + average);	
				} 
			        
				// Catch block for invalid non-numeric grade entries
				catch (NumberFormatException ex) 
				{
					javax.swing.JOptionPane.showMessageDialog(frame, "Error: Please enter valid numbers for all 4 grades.", "Input Error", javax.swing.JOptionPane.ERROR_MESSAGE);
			       	info.setText("Error: Please enter valid numbers for all 4 grades.");
			    } 
				
				// Catch block for file writing failures
				catch (IOException ex) 
				{
					info.setText("Error: Could not write to file.");
				}
			}
		});
		
		// ActionListener for viewing all saved file contents
		view.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				try 
				{
					BufferedReader reader = new BufferedReader(new FileReader("../Chapter11/src/Mastery/studentRecords.txt"));
					StringBuilder sb = new StringBuilder();
					String line;
					
					// Read lines iteratively until the end of the file
					while ((line = reader.readLine()) != null) 
					{
						sb.append(line).append("\n");
					}
					reader.close();
					
					// Display all loaded file contents inside the JTextArea
					info.setText(sb.toString());
					
				} 
				// Catch block if the file does not exist yet
				catch (IOException ex) 
				{
					info.setText("No saved records found yet.");
				}
			}
		});
	}
}