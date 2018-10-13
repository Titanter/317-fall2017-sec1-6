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
		//remove here to 
		double[][] similaritiesFound= new double [2][3];
		
		return similaritiesFound;
		// here this was created to remove compiler errors
	}

	/**
	 * 
	 * @param ratings
	 * @return all ratings made by userID for movies rated all the ratings of userid 1 is going to be in the array [1][...] 
	 */
	private static Rating [][] ratingByUser(Rating [] ratings){
		// remove here to 
		Rating [] [] individualRatings= new Rating [2][3];
		return individualRatings;
		// here this was created to remove compiler errors
	}
	
	/**
	 * 
	 * @param ratings
	 * @return the ammount of total users found in the rating file
	 */
	
	public static int countUsers(Rating[] ratings) {
		//At the moment i am assuming all the ratings for each user are grouped together  
		int tempUserId=ratings[0].getUserId();
		int counter=0;
		
		for (int i=1; i<ratings.length;i++) {
			if (tempUserId != ratings[i].getUserId()) {
				counter++;
			}
			tempUserId=ratings[i].getUserId();
		}
				return counter;
	}
	
	/**
	 * 
	 * @param similarUsers
	 * @return most similar other userID for each userID
	 */
	private static int [] mostSimilarUser (double [][] similarUsers){
		// remove here to 
		int [] similar= {1,2};
		
		return similar; 
		// here this was created to remove compiler errors
	}
	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one
	 */
	public Movie [] recommended (int userId, int n) {
		// remove here to 
			Movie test= new Movie("place holder so a");
			Movie test2= new Movie(" movie array can be made");
		Movie [] recomended= {test,test2};
		return recomended;
		// here this was created to remove compiler errors
	}
	
	
	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one of specific genre
	 */
	
	public Movie [] recommended (int userId,int n, String genre) {
		// remove here to 
		Movie test= new Movie("place holder so a");
		Movie test2= new Movie(" movie array can be made");
	Movie [] recomended= {test,test2};
	
	return recomended;
	// here this was created to remove compiler errors
		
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
