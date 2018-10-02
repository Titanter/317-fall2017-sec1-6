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
  public Rating(String data){
    String[] fields = data.split(",");
    if( fields.length < 0 || fields.length > 3){
      throw new IllegalArgumentException("There are too many commas"); 
    }
    this.userId = fields[0];
    this.movieId = fields[1];
    this.rating = Double.parseDouble(fields[2]);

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