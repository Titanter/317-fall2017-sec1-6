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
		
		String [] info = movieInfo.split(",");
		this.id = info[0];
		info[1]=info[1].replace("%2C", ",");
		if(info[1].contains("(")) {
			this.name = info[1].substring(0, info[1].indexOf("("));
			int yearOfMovieStart = info[1].indexOf("(");
			int yearOfMovieEnd = info[1].indexOf(")");
			String yearOfMovie = info[1].substring((yearOfMovieStart + 1), yearOfMovieEnd);
			this.year=Integer.parseInt(yearOfMovie);
		}
		else {
			this.name = info[1];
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
