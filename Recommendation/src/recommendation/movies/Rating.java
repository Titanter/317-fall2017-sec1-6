package recommendation.movies;

import recommendation.interfaces.Saveable;

public class Rating implements Saveable {
 /**
  * @param userId The users ID
  * @param movieId The movies ID
  * @param rating The rating of the movie
  */
  private int userId;
  private int movieId;
  private double rating;
  private String data;
   /*
    * @param userId
    * @param movieId
    * @param rating
    * 
    */
  public Rating(String data){
    String[] fields = data.split(",");
    if( fields.length < 0 || fields.length > 4 || fields.length == 1 || fields.length == 2){
      throw new IllegalArgumentException("There is not the correct amount of fields."); 
    }
    this.data=data;
    this.userId = Integer.parseInt(fields[0]);
    this.movieId = Integer.parseInt(fields[1]);
    this.rating = Double.parseDouble(fields[2]);

    if (rating > 10 || rating < 0 ){
      throw new IllegalArgumentException ("rating must be within 0 and 10");
    }
    
  }
  
  /**
   * @return data to save
   */
  public String toRawString() {
	  String s = this.data;
	  return s;
  }

   /*
    * @return userId
    */
  public int getUserId(){
    return this.userId;
  }
 /*
  * @return movieId
  */
  public int getMovieId(){
    return this.movieId;
  }
 /*
  * @return rating
  */
  public double getRating(){
    return this.rating;
  }
}
//done