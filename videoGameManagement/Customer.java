package videoGameManagement;
import java.util.ArrayList;

public class Customer implements Comparable<Customer> {
	private String name;
	private String address;
	private int age;
	// An array to display the games that customer owns
	private ArrayList<Game> owned;
	
	public Customer(String name, String address, int age) {
		this.name=name;
		this.address =address;
		this.age = age;
		owned = new ArrayList<Game>();
	    
	}
	
	public String getName() {
		return this.name;
	}
	public String getAddress() {
		return this.address;
	}
	public int getAge() {
		return this.age;
	}
	public ArrayList<Game> getGames(){
		return owned;
	}
	// This is to help us sort the customers name list alphabetically
	public int compareTo(Customer other) {
	    return this.name.compareTo(other.name);
	}
}