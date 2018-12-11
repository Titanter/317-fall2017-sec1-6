
/**
 * movie class is used for getting and organizing information
 * on movies 
 * @author Alex Bellerive & Philip Maglieri
 * @version 9/18/2018
 */

package recommendation.movies;
import recommendation.interfaces.Item;
import recommendation.interfaces.Saveable;



public class Movie implements Item, Saveable {
	/**
	 * @param name movie title
	 * @param year release year
	 * @param id  id in document
	 * @param genre type of movie
	 */
	
	private String name;
	private int year;
	private int id;
	private String [] genre;
	private String movieInfo;
	/**
	 * indexOf('[0-9])')
	 * change movie year
	 * @param movieInfo
	 */
	public Movie (String movieInfo ){
		
		String [] info = movieInfo.split(",");
		if(info.length != 3) {
			throw new IllegalArgumentException("Not a valid movie format.");
		}
		 
		this.id = Integer.parseInt(info[0]);
		info[1] = info[1].replace("%2C", ",");
		if(info[1].contains("(")) {
			int yearOfMovieEnd = info[1].lastIndexOf(")");
			int yearOfMovieStart = (yearOfMovieEnd-5);
			this.name = info[1].substring(0, yearOfMovieStart-1);
			String yearOfMovie = info[1].substring((yearOfMovieStart + 1), yearOfMovieEnd);
			this.year = Integer.parseInt(yearOfMovie.replaceAll("[^0-9]",""));
		}
		else {
			this.name = info[1];
			this.year = -1;
		}
		this.genre = info[2].split("[|]");
		this.movieInfo=movieInfo;
	}
	/**
	 * 
	 * @return movie title
	 */
	public String getName() {
		return this.name;
	}
	/**
	 * 
	 * @return release year
	 */
	public int getYear() {
		return this.year;
	}
	
	/**
	 * 
	 * @return movie id
	 */
	
	public int getId() {
		return this.id;
	}
	
	/**
	 * 
	 * @return genres of movie in array
	 */
	public String [] getGenres() {
		String [] copyGenre = new String [this.genre.length];
		for (int i=0; i< this.genre.length;i++) {
			copyGenre[i] = this.genre[i];			
		}
		
		return copyGenre;
	}
	
	/**
	 * 
	 * @param newGenre
	 * @return boolean if genre is in array
	 */
	public boolean hasGenre(String newGenre) {
		for (int i = 0 ; i < this.genre.length; i++) {
		if (this.genre[i].equals(newGenre) ) {
			return true;
		}
		}
		return false; 
				
}
	 /**
	   * @return data to save
	   */
	  public String toRawString() {
		  String s = this.movieInfo;
		  return s;
	  }
}
