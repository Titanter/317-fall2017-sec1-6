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
	
	public Movie (String movieInfo ){
		
		String [] info = String.Split(,);
		this.id = info[0];
		
		if(info[1].Contains("(")) {
			this.name = info[0].substring(0, info[0].indexOf("("));
			int yearOfMovieStart = info[1].indexOf("(");
			int yearOfMovieEnd = info[1].indexOf(")");
			this.year = info[1].substring((yearOfmovieStart + 1), yearOfMovieEnd);
		}
		else {
			this.name = info[0].substring(0, info[0].indexOf(","))
			this.year = -1;
		}
		
		this.genre = info[2].split("|");
		
		
	
		
	}
	
	
	
	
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
