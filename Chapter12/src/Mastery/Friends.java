package Mastery;

import java.util.Scanner;

public class Friends
{
	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);
		FriendsDB db = new FriendsDB();
		int choice = 0;

		while (choice != 6)
		{
			System.out.println("\n1. Add a friend.");
			System.out.println("2. Display friends by last name.");
			System.out.println("3. Display friends by first name.");
			System.out.println("4. Find a friend.");
			System.out.println("5. Delete a friend.");
			System.out.println("6. Quit.");
			System.out.print("Enter choice: ");

			if (input.hasNextInt())
			{
				choice = input.nextInt();
				input.nextLine(); // consume newline
			}
			else
			{
				input.nextLine(); // discard invalid input
				choice = 0;
			}

			if (choice == 1)
			{
				db.addFriend();
			}
			else if (choice == 2)
			{
				db.displayFriends(0);
			}
			else if (choice == 3)
			{
				db.displayFriends(1);
			}
			else if (choice == 4)
			{
				System.out.print("First name: ");
				String fName = input.nextLine();
				System.out.print("Last name: ");
				String lName = input.nextLine();
				db.findFriend(fName, lName);
			}
			else if (choice == 5)
			{
				System.out.print("First name: ");
				String fName = input.nextLine();
				System.out.print("Last name: ");
				String lName = input.nextLine();
				db.deleteFriend(fName, lName);
			}
			else if (choice == 6)
			{
				db.update();
				System.out.println("Friend records saved. Goodbye!");
			}
			else
			{
				System.out.println("Invalid choice. Please enter 1-6.");
			}
		}

		input.close();
	}
}
/* Screen Dump

There are no existing friend records in your database.

1. Add a friend.
2. Display friends by last name.
3. Display friends by first name.
4. Find a friend.
5. Delete a friend.
6. Quit.
Enter choice: 1
First name: Saeid
Last name: Abdalla
Telephone number: 403 999 9999
EMail address: saeida3@educbe.ca
Friend record added.

1. Add a friend.
2. Display friends by last name.
3. Display friends by first name.
4. Find a friend.
5. Delete a friend.
6. Quit.
Enter choice: 2
Abdalla, Saeid
403 999 9999
saeida3@educbe.ca


1. Add a friend.
2. Display friends by last name.
3. Display friends by first name.
4. Find a friend.
5. Delete a friend.
6. Quit.
Enter choice: 3
Saeid Abdalla
403 999 9999
saeida3@educbe.ca


1. Add a friend.
2. Display friends by last name.
3. Display friends by first name.
4. Find a friend.
5. Delete a friend.
6. Quit.
Enter choice: 4
First name: Saeid
Last name: Abdalla
Saeid Abdalla
403 999 9999
saeida3@educbe.ca


1. Add a friend.
2. Display friends by last name.
3. Display friends by first name.
4. Find a friend.
5. Delete a friend.
6. Quit.
Enter choice: 5
First name: Saeid
Last name: Abdalla
Friend record removed.

1. Add a friend.
2. Display friends by last name.
3. Display friends by first name.
4. Find a friend.
5. Delete a friend.
6. Quit.
Enter choice: 6
Friend records saved. Goodbye!

*/