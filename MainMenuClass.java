/**
 * 
 */
package roommanagementsystem;

import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * 
 */
public class MainMenuClass {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		

		
		System.out.print("-- Room Recommendation System --");
		
		Scanner scan = new Scanner(System.in);
		
		RoomManagement manager = new RoomManagement();
		
		manager.loadData("rooms.txt");
		
		
		manager.printRoomDetails();
		
		while(true) {	
		
		System.out.print("\n~~~~~~~~~~~~Main Menu~~~~~~~~~~~~");
		System.out.print("\n\t 1. Reserve Room");
		System.out.print("\n\t 2. Cancel Room");
		System.out.print("\n\t 3. View Room Reservations");
		System.out.print("\n\t 4. Exit Application");
		System.out.print("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		
		System.out.print("\n\n Enter your Choice: ");
		
		int choice = scan.nextInt();
		
		switch(choice) {
		
		case 1:
			System.out.print("\nYou clicked option 1");
			
			manager.reserveRoom();
			break;
		
		case 2:
			System.out.print("\nYou clicked option 2");
			break;
			
		case 3:
			System.out.print("\nYou clicked option 3");
			break;
			
		case 4:
			System.out.print("\nYou clicked option 4");
			
			manager.saveRoomData("rooms.txt");
			return;
			
		default:
			System.out.print("\nWrong Input. Try again.");
		
		} // end of switch
		
		} // end of while loop
		

	} // end of main

} //end of class
