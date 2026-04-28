/**
 * 
 */
package roommanagementsystem;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * 
 */
public class RoomManagement {
	
	// Part 1. Data Members
	
	ArrayList<Room> roomsList = new ArrayList();
	
	
	// Part 2. Member Functions
	
	public RoomManagement() {
		
	}
	
	// Load Data Function
	
	public void loadData(String fileName) throws FileNotFoundException {
		
		System.out.print("\n Loading Data from .... " +fileName);
		
		FileReader read = new FileReader(fileName);
		
		Scanner fileScanner = new Scanner(read);
		
		while(fileScanner.hasNext()) {
			
			String line = fileScanner.nextLine();
			
			String elements[] = line.split(" ");
			
			String roomNum = elements[0];
			
			String roomClass = elements[1];
			
			boolean isWindows = Boolean.parseBoolean(elements[2]);
			
			boolean isTable = Boolean.parseBoolean(elements[3]);
			
			double roomPrice = Double.parseDouble(elements[4]);
			
			String email = elements[5];
			
			
			Room tempRoom = new Room(roomNum, roomClass, isWindows, isTable, roomPrice, email);
			
			this.roomsList.add(tempRoom);
		}
		
		
		
	}
	
	// Reserve room function
	
	public void reserveRoom() {
		
		System.out.print("\nEnter the room Number to reserve: ");
		Scanner scan = new Scanner(System.in);
		String userInput = scan.next();
		System.out.print("\nEnter your email: ");
		
		String userEmail = scan.next();
		
		
		for (Room room : roomsList) {
			
			if(room.getRoomNumber().equals(userInput)) {
				
				room.setEmail(userEmail);
			}
			
			room.printRoom();			
			
		}
		
		
		
	}
	
	// Print Room details
	
	public void printRoomDetails() {
		
		System.out.print("\n\nPrinting Room Details....\n");
		
		for (Room room : roomsList) {
			
			room.printRoom();			
			
		}
		
		System.out.print("\n\n");
	}
	
	// Save Room Data
	
	public void saveRoomData(String filePath) throws FileNotFoundException {
		
		PrintWriter write = new PrintWriter(filePath);
		
		for (Room room : roomsList) {
			
			// Converts room objects to String
			String line = room.toString();
			
			write.print(line);
			
		}
		
		write.close();		
		
	}

}
