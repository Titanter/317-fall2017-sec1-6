/*
 * RatingTest is a test class for the Rating class. It tests the constructor and every method in the Rating class.
 */


import recommendation.movies.Rating;

public class RatingTest{
  public static void main(String[] args){
    Rating test = new Rating("5", "7492", 9.5);
    System.out.println("the userId is: " + test.getUserId());
    if (test.getUserId().equals("5")){
      System.out.println("Test Passed");
    }
    else{
     System.out.println("Test Failed"); 
    }
    System.out.println("the movieId is: " + test.getMovieId());
    if (test.getMovieId().equals("7492")){
      System.out.println("Test Passed");
    }
    else{
     System.out.println("Test Failed"); 
    }
    System.out.println("the movies rating is: " + test.getRating());
    if (test.getRating() == 9.5){
      System.out.println("Test Passed");
    }
    else{
     System.out.println("Test Failed"); 
    }
    
    Rating testOne = new Rating("6", "7493", 99.5);
    System.out.println("the userId is: " + testOne.getUserId());
    System.out.println("the movieId is: " + testOne.getMovieId());
    System.out.println("the movies rating is: " + testOne.getRating());
  }
}