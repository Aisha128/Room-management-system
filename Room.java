/**
 * 
 */
package roommanagementsystem;

/**
 * 
 */
public class Room {
	
	// Part 1. Data Members
	
	private String roomNum;
	
	private String roomClass;
	
	private boolean isWindows;
	
	private boolean isTable;
	
	private double roomPrice;
	
	private String email;
	
	// Part 2. Member Functions
	
	// The constructor function
	
	public Room(String rNo, String rClass, boolean isWin, boolean isTab, double rPrice, String email){
		
		this.roomNum = rNo;
		
		this.roomClass = rClass;
		
		this.isWindows = isWin;
		
		this.isTable = isTab;
		
		this.roomPrice = rPrice;
		
		this.email = email;
		
	}
	
	// Getter and Setter Methods
	
	public String getRoomNumber() {
		return this.roomNum;
	}
	
	public String getEmail() {
		return this.email;
	}
	
	public void setRoomNumber(String rNo) {
		this.roomNum = rNo;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	// Print Individual Room Data
	
	public void printRoom() {
		
		System.out.print("\n"+this.roomNum+"\t"+this.roomClass+"\t"+this.isWindows+"\t"+this.isTable+"\t"+this.roomPrice+"\t"+this.email);
	}
	
	// Converts room objects to String
	
	public String toString() {
		
		String line;
		
		line = this.roomNum+" "+this.roomClass+" "+this.isWindows+" "+this.isTable+" "+this.roomPrice+" "+this.email+"\n";
		
		return line;
		
	}
	

}
