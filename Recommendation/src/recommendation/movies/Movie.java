/**
 * 
 */
package recommendation.movies;
import recommendation.interfaces.Item;

/**
 * @author Alex
 *
 */
public class Movie implements Item {
	private String name;
	private int year;
	private String id;
	private String [] genre;
	
	public String getName() {
		return this.name;
	}
	
	private int getYear() {
		return this.year;
	}
	
	private String getId() {
		return this.id;
	}
	
	private String [] getGenre() {
		return this.genre;
	}
	
	private boolean hasGenre(String newGenre) {
		for (int i=0 ; i < this.genre.length; i++) {
		if (this.genre[i] == newGenre) {
			return true;
		}
		}
		return false; 
				
}
}
