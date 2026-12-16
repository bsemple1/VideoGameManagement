package tests;

import static org.junit.Assert.*;

import org.junit.Test;

import videoGameManagement.*;

// I used AI to help me with the assert false statement for these release tests
public class ReleaseTests {
	@Test
	public void noCopies() {
	    VideoGameStore manager = new VideoGameStore();

	    manager.addCustomer("Bob", "123 Main Street", 20);
	    manager.addGame("Minecraft", 0, "E");

	    boolean result = manager.buyGame("Bob", "Minecraft");

	    assertFalse(result);
	}
	
	@Test
	public void returnUnownedGame() {
		VideoGameStore manager = new VideoGameStore();

	    manager.addCustomer("Bob", "123 Main Street", 20);
	    manager.addGame("Minecraft", 1, "E");

	    boolean result = manager.returnGame("Bob", "Minecraft");

	    assertFalse(result);
	}
	
	@Test
	public void transferDuplicateGame() {
		VideoGameStore manager = new VideoGameStore();

	    manager.addCustomer("Bob", "123 Main Street", 20);
	    manager.addCustomer("Joe", "345 West Street", 19);
	    manager.addGame("Minecraft", 1, "E");
	
	    manager.buyGame("Joe", "Minecraft");
	    manager.buyGame("Bob", "Minecraft");

	    boolean result = manager.transferGame("Joe", "Minecraft", "Bob");

	    assertFalse(result);
	}
}
