import recommendation.movies.Rating;
import recommendation.movies.*;
public class RatingTest{
  public static void main(String[] args){
		Rating test = new Rating("5,7492,9.5");
    
		Rating test2 = new Rating("5,7492,9.5");
	    String s = test2.toRawString();
		System.out.println(s);
		
    System.out.println("the userId is: " + test.getUserId());
    if (test.getUserId() == 5){
      System.out.println("Test Passed");
    }
    else{
     System.out.println("Test Failed"); 
    }
    System.out.println("the movieId is: " + test.getMovieId());
    if (test.getMovieId() == 7492){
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
    
    Rating testOne = new Rating("6,7493,99.5");
    System.out.println("the userId is: " + testOne.getUserId());
    System.out.println("the movieId is: " + testOne.getMovieId());
    System.out.println("the movies rating is: " + testOne.getRating());
    
    
    /*Delete all under this

	
    Rating test2=new Rating("7,123,1.7");
    Rating test3=new Rating("7,125,9.9");
    Rating test4=new Rating("7,13,6");
    Rating test5=new Rating("7,123,1.7");
    
    Rating test6=new Rating("49,125,9.9");
    Rating test7=new Rating("46,125,9.9");
    
    Rating test8=new Rating("66,13,6");
    
    Rating [] testCouting = {test,test2,test3,test4,test5,test6,test7,test8};
  //System.out.println(PersonalizedRecomender.countUsers(testCouting));
   //System.out.println(PersonalizedRecomender.countRatingsByUsers(testCouting)[7]);
    Rating [] [] TestDoub=(PersonalizedRecomender.ratingByUser(testCouting));
   // System.out.println(TestDoub[66][0].getRating());
   // System.out.println("double array length "+TestDoub[7].length);
  /** for(int i=0; i<TestDoub.length; i++) {
    	for (int j=0; j<TestDoub[i].length; i++) {
    	System.out.println(TestDoub[i][j].getUserId());
    	} 
   }**/
  }
}