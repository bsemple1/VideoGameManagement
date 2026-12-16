package videoGameManagement;

import java.util.ArrayList;
import java.util.Collections;

public class VideoGameStore implements VideoGameInt {
	private ArrayList<Game> games;
	private ArrayList<Customer> customers;
	
	
	public VideoGameStore() {
		customers = new ArrayList<Customer>();
		games = new ArrayList<Game>();
	}
	
	@Override
	public void addCustomer(String name, String address, int age) {
		Customer customer = new Customer(name, address, age);
		customers.add(customer);
		
	}

	@Override
	public void addGame(String name, int copiesAvailable, String rating) {
		Game game = new Game(name, copiesAvailable, rating);
		games.add(game);
		
	}

	@Override
	public String getAllCustomerInfo() {
		String result = "***** Customers' Information *****\n";
	    // Sorts alphabetically
		Collections.sort(customers);
		for(int i =0; i<customers.size(); i++) {
			// Loops through and gets each customer
			Customer a = customers.get(i);
			// Then it prints all of their information
			result+= "Name: " + a.getName();
			result+= ", Address: " + a.getAddress();
			result+= ", Age: " + a.getAge() + "\n";
			result+= "Games Owned: " + a.getGames() + "\n";
		}
		// Returns the printed results
		return result;
	}

	@Override
	public String getAllGameInfo() {
		String result = "***** Game Information *****\n";
		// Sorts alphabetically
		Collections.sort(games);
		for(int i = 0; i< games.size(); i++) {
			// Then it loops through all games in the game array
			Game g = games.get(i);
			// Prints the title and amount of copies available for each game
			result+= "Title: " + g.getTitle();
			result+= ", Copies Available: " + g.getCopies();
			result+= ", Game Rating: " + g.getRating() + "\n";
		}	
		return result;
	}

	@Override
	public boolean buyGame(String customerName, String gameName) {
		// Loops through each customer
				for(int i = 0; i<customers.size(); i++) {
					Customer a = customers.get(i);
					// Finds if the customers name is the one in the parameter
					if(customerName.equals(a.getName())) {
						// If so then it looks through the customers
						// queue list to see if that game is in there
						for(int j = 0; j<games.size(); j++) {
							Game b = games.get(j);
							// If it is then it will add it to their owned list
							if(b.getTitle().equals(gameName)){
								// Checks to see if the customer is old enough
								// to buy the game or if there's a copy of that
								// game left
								if((b.getRating().equals("M") 
										&& a.getAge()<16) 
										|| b.getCopies() <= 0) {
									return false;
								}
								else {
								   // If so, then the games total copies goes
								   // down and the game gets added to the 
								   // customers game list.
								   b.setCopies(b.getCopies()-1);
							  	   return a.getGames().add(b);
								}
							}
						}
						
					}
				}
				return false;
	}

	@Override
	public boolean returnGame(String customerName, String gameName) {
		// Loops through all of the customers
				for(int i = 0; i<customers.size(); i++) {
					Customer a = customers.get(i);
					// Once it finds the customers name then it will go through
					// the Game list that they have
					if(customerName.equals(a.getName())) {
						for(int j = 0; j<a.getGames().size(); j++) {
							Game b = a.getGames().get(j);
							// If it finds the title of the game for that customer then
							// it will remove the game from the list, and set the copies
							// of that game back to whatever it was +1.
							if(b.getTitle().equals(gameName)) {
								a.getGames().remove(b);
								b.setCopies(b.getCopies()+ 1);
								// returns true once to copy is removed and
								// added back to availableCopies
								return true;
							}
						}
						
					}
				}
				return false;
	}

	@Override
	public boolean transferGame(String customerName, String gameName, String otherCustomer) {
		// Loop through all customers
	    for (int i = 0; i < customers.size(); i++) {
	        Customer a = customers.get(i);

	        // Finds the first customer in the system
	        if (customerName.equals(a.getName())) {

	            // Loop through the first customer's games
	            for (int j = 0; j < a.getGames().size(); j++) {
	                Game b = a.getGames().get(j);
	                // Find the game they want to transfer
	                if (b.getTitle().equals(gameName)) {
	                    // Loop through all customers again to find the other
	                	// customer
	                    for (int k = 0; k < customers.size(); k++) {
	                        Customer c = customers.get(k);
	                        // Find the second customer
	                        if (otherCustomer.equals(c.getName())) {
	                            // Loops through the second customers games
	                        	for (int l = 0; l < c.getGames().size(); l++) {
	            	                Game d = c.getGames().get(l);
	            	                // Won't let the person get transfered a game
	            	                // if they already have the game
	            	                if(d.getTitle().equals(gameName)
	            	                		|| (b.getRating().equals("M")
	            	                		&& c.getAge()<16)) {
	            	                         
	            	                  return false;
	            	                }
	            	                a.getGames().remove(b);
	    	                        c.getGames().add(b);
	    	                        return true;
	                        	}
	                   
	                        }
	                    }
	                }
	            }
	        }
	    }
	    return false;
	}
	
	@Override
	public int searchGame(String gameTitle, int index) {
		   // Base case
	    if (index >= games.size()) {
	        return -1;
	    }
	    // Checks to see if that array index has a game title that
	    // matches the one in the parameter
	    if (games.get(index).getTitle().equals(gameTitle)) {
	        return index;
	    }
	    // Recursive call
	    return searchGame(gameTitle, index + 1);
	}	
	

}
