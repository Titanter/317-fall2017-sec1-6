package recommendation.movies;
public class Rating {
 /**
  * @param userId The users ID
  * @param movieId The movies ID
  * @param rating The rating of the movie
  */
  private String userId;
  private String movieId;
  private double rating;
  
   /*
    * @param userId
    * @param movieId
    * @param rating
    * 
    */
  public Rating(String userId, String movieId, double rating ){
    this.userId = userId;
    this.movieId = movieId;
    this.rating = rating;
    if (rating > 10 || rating < 0 ){
      throw new IllegalArgumentException ("rating must be within 0 and 10");
    }
  }
   /*
    * @return userId
    */
  public String getUserId(){
    return this.userId;
  }
 /*
  * @return movieId
  */
  public String getMovieId(){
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