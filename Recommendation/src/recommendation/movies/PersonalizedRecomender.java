/**
 * 
 */
package recommendation.movies;
import recommendation.interfaces.*;
import recommendation.fileio.*;
/**
 * @author Alex
 *
 */
public class PersonalizedRecomender implements IMovieRecommender {

	private double [][] similarities; // holds for each other user , like mostSimilarUser
	private int [] mostSimilarUser; // holds the most simlar userid based on person ratings
	private Rating[][] ratings; // holds each users rating for each movie they rated
	
	
	public PersonalizedRecomender( Movie[] movies, Rating [] ratings ) {
		this.similarities= similaritiesCalculator(ratings);
		this.ratings = ratingByUser(ratings);
		this.mostSimilarUser=mostSimilarUser(this.similarities);
		
	}
	/**
	 * 
	 * @param ratings
	 * @return similarity rating to each other userID
	 */
	private static double[][] similaritiesCalculator(Rating[] ratings) {
		double[][] similaritiesFound;
		
		return similaritiesFound;
	}

	/**
	 * 
	 * @param ratings
	 * @return all ratings made by userID for movies rated all the ratings of userid 1 is going to be in the array [1][...] 
	 */
	private static Rating [][] ratingByUser(Rating [] ratings){
		Rating [] [] individualRatings;
		
		
	}
	
	/**
	 * 
	 * @param ratings
	 * @return the ammount of total users found in the rating file
	 */
	
	private static int countUsers(Rating[] ratings) {

		
	}
	
	/**
	 * 
	 * @param similarUsers
	 * @return most similar other userID for each userID
	 */
	private static int [] mostSimilarUser (double [][] similarUsers){
		
		
		
	}
	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one
	 */
	public Movie [] recommended (int userId, int n) {
			
		
		
	}
	
	
	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one of specific genre
	 */
	
	public Movie [] recommended (int userId,int n, String genre) {
		
		
	}
	/**
	 * 		int numUsers = 0;
		for (int i = 0; i<ratings.length; i++) {
			if(numUsers < ratings[i].getUserId() ) {
				numUsers++;
			}
		}
		return numUsers;

	 * 
	 * 
	 */
	
	
	
	
	
	
	
	
}
