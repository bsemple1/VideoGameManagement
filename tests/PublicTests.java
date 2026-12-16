package tests;

import static org.junit.Assert.*;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import videoGameManagement.*;
import java.util.ArrayList;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

public class PublicTests {
	@Test
	public void pubAddingCustomers() {

	    String testName = "pubAddingCustomers";

	    StringBuffer resultsBuffer = new StringBuffer();

	    VideoGameStore manager = new VideoGameStore();

	    manager.addCustomer("Lucky, John", "123 Main Street", 25);
	    manager.addCustomer("Rogers, Sarah", "456 Oak Street", 30);

	    resultsBuffer.append(manager.getAllCustomerInfo());

	    assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}
	
	@Test
	public void pubAddingGames() {
		String testName = "pubAddingGames";
		
		StringBuffer resultsBuffer = new StringBuffer();
		
		VideoGameStore manager = new VideoGameStore();
		
		manager.addGame("Rocket League", 4, "E");
		manager.addGame("Minecraft", 8, "E");
		manager.addGame("Call of Duty", 2, "M");
		
		resultsBuffer.append(manager.getAllGameInfo());
		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
		
	}
	
	@Test
	public void pubBuyAndReturnGames() {
		String testName = "pubBuyAndReturnGames";
		
		StringBuffer resultsBuffer = new StringBuffer();
		
		VideoGameStore manager = new VideoGameStore();
		
		manager.addCustomer("Lucky, John", "123 Main Street", 25);
	    manager.addCustomer("Rogers, Sarah", "456 Oak Street", 30);
	    manager.addCustomer("Jacobs, Cole", "789 Green Street", 14);
	    manager.addGame("Rocket League", 4, "E");
		manager.addGame("Minecraft", 8, "E");
		manager.addGame("Call of Duty", 2, "M");
		
		manager.buyGame("Lucky, John", "Call of Duty");
		manager.buyGame("Rogers, Sarah", "Rocket League");
		manager.buyGame("Jacobs, Cole", "Minecraft");
		manager.buyGame("Jacobs, Cole", "Call of Duty");
		manager.returnGame("Rogers, Sarah", "Rocket League");
	
		resultsBuffer.append(manager.getAllCustomerInfo());
		resultsBuffer.append(manager.getAllGameInfo());
		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}
	
	@Test
	public void pubBuyAndReturnGamesTwo() {
		String testName = "pubBuyAndReturnGamesTwo";
		
		StringBuffer resultsBuffer = new StringBuffer();
		
		VideoGameStore manager = new VideoGameStore();
		
		manager.addCustomer("Bolen, Gavin", "10 Sunset Avenue", 18);
		manager.addGame("GTA6", 3, "M");
		manager.addGame("Madden", 0, "E");
		manager.addGame("Fortnite", 1, "E");
		
		manager.buyGame("Bolen, Gavin", "GTA6");
		manager.buyGame("Bolen, Gavin", "Madden");
		manager.buyGame("Bolen, Gavin", "Fortnite");
		manager.returnGame("Bolen, Gavin", "Fortnite");
		
		
		resultsBuffer.append(manager.getAllCustomerInfo());
		resultsBuffer.append(manager.getAllGameInfo());
		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}
	
	@Test
	public void pubSearchGame() {
		String testName = "pubSearchGame";
		
		StringBuffer resultsBuffer = new StringBuffer();
		
		VideoGameStore manager = new VideoGameStore();
		
		manager.addGame("Fall Guys", 4, "E");
		manager.addGame("Fortnite", 2, "E");
		manager.addGame("Minecraft", 2, "E");
		manager.addGame("GTA6", 1, "M");
		manager.addGame("Call Of Duty", 3, "M");
		
		resultsBuffer.append("The found catalog for the game: Minecraft is: " +
		manager.searchGame("Minecraft", 0));		
		
		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}
	
	@Test
	public void pubTransferGame() {
		String testName = "pubTransferGame";
		
		StringBuffer resultsBuffer = new StringBuffer();
		
		VideoGameStore manager = new VideoGameStore();
		
		manager.addCustomer("Bob, Joe", "124 Greek Lane", 34);
		manager.addCustomer("Bob, Adam", "124 Greek Lane", 12);
		
		manager.addGame("Call of Duty", 3, "M");
		manager.addGame("GTA6", 5, "M");
		manager.addGame("Angry Birds", 7, "E");
		manager.addGame("Minecraft", 6, "E");
		
		manager.buyGame("Bob, Joe", "Call of Duty");
		manager.buyGame("Bob, Joe", "GTA6");
		manager.buyGame("Bob, Joe", "Angry Birds");
		manager.buyGame("Bob, Adam", "Minecraft");
		
		resultsBuffer.append(manager.getAllCustomerInfo() 
				+  manager.getAllGameInfo()
				+ "Now after transfer...\n");
		manager.transferGame("Bob, Joe", "Angry Birds", "Bob, Adam");
		manager.transferGame("Bob, Joe", "Call of Duty", "Bob, Adam");
		manager.transferGame("Bob, Joe", "Minecraft", "Bob, Adam");
		
		resultsBuffer.append(manager.getAllCustomerInfo());
	
		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}
}
