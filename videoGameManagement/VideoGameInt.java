package videoGameManagement;
import java.util.ArrayList;


public interface VideoGameInt {

	// Gets a customers information and adds that customer to the 
	// list.
	public void addCustomer(String name, String address, int age);
	
	// Gets a games information then adds that game to the list.
	public void addGame(String name, int copiesAvailable, String rating);
	
	// Gets a String that returns all of the information about the customer.
	public String getAllCustomerInfo();
	
	// Gets a String that returns all of the information about the game.
	public String getAllGameInfo();
	
	// Allows for a customer to buy a game and add it to their owned list
	// unless it's out of stock.
	// Returns true if that game was added successfully and false if it wasn't.
	public boolean buyGame(String customerName, String gameName);
	
	// Allows for a customer to refund a game and remove it from their owned list.
	// Once done so, it will add one back
	// Returns true if that game was returned successfully and false if it wasn't.
	public boolean returnGame(String customerName, String gameName);
	
	// Lets a customer transfer a game in their owned library to another customer
	// Returns true if the customer gets the game transferred successfully and 
	// returns false if it doesn't.
	public boolean transferGame(String customerName, String gameName, String otherCustomer);
	
	// Returns the index where the specified game title is found
	public int searchGame(String gameTitle, int index);
}
