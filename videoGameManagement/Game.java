package videoGameManagement;

public class Game implements Comparable<Game>{
	private String title;
	private int copiesAvailable;
	private String rating;
	
	public Game(String title, int copiesAvailable, String rating) {
		this.title = title;
		this.copiesAvailable = copiesAvailable;
		this.rating = rating;
	}
	
	public String toString() {
		return title;
	}
	
	public String getTitle() {
		return this.title;
	}
	
	public int getCopies() {
		return this.copiesAvailable;
	}
	
	public String getRating() {
		return this.rating;
	}
	
	public void setCopies(int addedCopies) {
		this.copiesAvailable = addedCopies;
	}
	// This is to help us sort all of the games alphabetically
	public int compareTo(Game other) {
	    return this.title.compareTo(other.title);
	}
}
