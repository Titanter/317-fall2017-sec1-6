public class Rating {
  private String userId;
  private String movieId;
  private double rating;
  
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
  
  public String getUserId(){
    return this.userId;
  }
  
  public String getMovieId(){
    return this.movieId;
  }
  
  public double getRating(){
    return this.rating;
  }
}