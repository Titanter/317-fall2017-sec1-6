/**
 * 
 */

/**
 * @author Alex
 *
 */
import recommendation.movies.*;
import recommendation.interfaces.*;
import java.io.IOException;

import recommendation.fileio.*;
public class PersonalizedRecomenderTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		//Tests to do
		//mostSimilarUser
		
		//similaritiesCalculator
		//mostSimilarUser
		
		
		Movie [] movies;
		Rating [] ratings;
		try {
			movies = MovieLensFileReader.loadMovies("..\\317-fall2017-sec1-6\\Recommendation\\datafiles\\sorted\\movies.csv");
			ratings = MovieLensFileReader.loadRatings("..\\317-fall2017-sec1-6\\Recommendation\\datafiles\\sorted\\ratings.csv");
			//similaritiesCreator(rating);
		} catch (IOException e) {
			throw new IllegalArgumentException("Invalid entries entered.");
		}

		//Count users Test
		Rating test1 = new Rating("5,7492,9.5");
	    Rating test2=new Rating("7,123,1.7");
	    Rating test3=new Rating("7,125,9.9");
	    Rating test4=new Rating("7,13,6");
	    Rating test5=new Rating("7,123,1.7");
	    Rating test6=new Rating("46,125,9.9");
	    Rating test7=new Rating("49,125,9.9");
	    Rating test8=new Rating("66,13,6");
	    Rating [] testCouting = {test1,test2,test3,test4,test5,test6,test7,test8};
	  
	    if(PersonalizedRecommender.countUsers(testCouting) == 66) {
	    	System.out.println("Pass the length of the users was : "+ PersonalizedRecommender.countUsers(testCouting) );
	    }
	    else {
	    	System.out.println("Fail the length of the users was : "+PersonalizedRecommender.countUsers(testCouting) );
	    }
	    if(PersonalizedRecommender.countUsers(ratings) == 671) {
	    	System.out.println("Pass the length of the users was : "+ PersonalizedRecommender.countUsers(ratings) );
	    }
	    else {
	    	System.out.println("Fail the length of the users was : "+ PersonalizedRecommender.countUsers(ratings) );
	    }
	    if(PersonalizedRecommender.countUsers(ratings) != ratings.length) {
	    	System.out.println("Pass the ratings files length doesnt equal the length of the ratings file which is : "+ratings.length);
	    }
	    else {
	    	System.out.println("Fail the ratings files length doesnt equal the length of the ratings file it should be : "+PersonalizedRecommender.countUsers(ratings));
	    }
		
	    //Tests for countRatingsByUsers
	    int [] testRatingByUsers=PersonalizedRecommender.countRatingsByUsers(testCouting);
	    int [] testRatingFromFile=PersonalizedRecommender.countRatingsByUsers(ratings);
	    if(testRatingByUsers[7] ==4) {
	    	System.out.println("Pass user 7 has total ratings of "+testRatingByUsers[7]);
	    }
	    else {
	    	System.out.println("Fail the user 7 has total ratings of "+testRatingByUsers[7]);
	    	
	    }
	    if(testRatingByUsers[1]!=4) {
	    	System.out.println("Pass the user 1 has total ratings of  " +testRatingByUsers[1]);
	    }
	    else {
	    	System.out.println("Fail the length of array at 1 is not 4 it is " +testRatingByUsers[1]);
	    }
	    if(testRatingFromFile[60] == 55) {
	    	System.out.println("Pass the user 60 has total ratings of "+testRatingFromFile[60] );
	    }
	    else {
	    	System.out.println("Fail the user 60 has total ratings of "+testRatingFromFile[60] );
	    }
	    
	    //Tests for ratingByUser
	   /* Rating [] [] TestDoub=(PersonalizedRecomender.ratingByUser(testCouting));
	    if(TestDoub[5][0].getRating()==9.5) {
	    System.out.println("Pass the first rating for user 5 is "+TestDoub[5][0].getRating());
	    }
	    else {
	    	System.out.println("Fail the proper first rating for user 5 is "+TestDoub[5][0].getRating());
	    }
	    
	    /*Test to similaritiesCalculator
	    
	    double [][] testForSimilarities=PersonalizedRecomender.similaritiesCalculator(testCouting);
	    for (int i=0;i<testForSimilarities.length-1;i++) {

	    	    System.out.println(testForSimilarities[8][i]);
	    	}
	    */	    
	    //Tests for mostSimilarUser
	    //int [] testMostSim=PersonalizedRecommender.mostSimilarUser(TestDoub);
	    //System.out.println(testMostSim[1]);
	    
		
	    
	}

	
	
	

}
