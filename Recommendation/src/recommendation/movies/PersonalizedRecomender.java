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
	private Rating [][] ratings; // holds each users rating for each movie they rated
	private int numUsers; // number of users 
	private Movie [] movies;
	
	public PersonalizedRecomender( Movie[] movies, Rating [] ratings ) {
		this.movies = movies;
		this.numUsers = countUsers(ratings);
		this.ratings = ratingByUser(ratings);
		this.similarities = similaritiesCalculator(ratings);
		this.mostSimilarUser = mostSimilarUser(this.similarities);
		
	}
	/**
	 * 
	 * @param ratings
	 * @return similarity rating to each other userID
	 */
	private static double[][] similaritiesCalculator(Rating[] ratings) {
		
		double[][] similaritiesFound = new double [ratings.length][ratings.length];
		
		for(int i = 0; i < similaritiesFound.length; i++) {
			for(int j = 0; j < similaritiesFound[i].length; j++) {
				if (!(i+1 == j+1)) {
					int user1 = ratings[i].getUserId();
					if (user1 != i+1) {
						similaritiesFound[i][j] = 0;
					}else {
						double similScore = 0;
						for (int k = 0; k < similaritiesFound.length; k++) {
							int userCheck1 = ratings[k].getUserId();
							if (user1 == userCheck1) {
								for (int l = 0; l < similaritiesFound.length; l++) {
									int user2 = ratings[j].getUserId();
									int userCheck2 = ratings[l].getUserId();
									if (user2 == userCheck2) {
										int userMovie1 = ratings[k].getMovieId();
										int userMovie2 = ratings[l].getMovieId();
										if (userMovie1 == userMovie2) {
											double userRating1 = ratings[k].getRating();
											double userRating2 = ratings[l].getRating();
											double result = userRating1*userRating2;
											similScore += result;
										}
									}
								}
							}
						}
						similaritiesFound[i][j] = similScore;
					}
				}else {
					similaritiesFound[i][j] = 0;
				}
			}
		}
		return similaritiesFound;
	}

	/**
	 * 
	 * @param ratings
	 * @return all ratings made by userID for movies rated all the ratings of userid 1 is going to be in the array [1][...] 
	 */
	public static Rating [][] ratingByUser(Rating [] ratings){
		int []numRatingsByUser = new int[countUsers(ratings)];
		//Rating temp;
		int counter=0;
		int tempUserId = ratings[0].getUserId();
		Rating [] [] individualRatings = new Rating [countUsers(ratings)][];
		
		for (int i=0;i<ratings.length;i++) {
				if(ratings[i].getUserId() == tempUserId) {
					counter++;
					numRatingsByUser[i]= counter;	
					System.out.println("ratings found" +numRatingsByUser[i]);
					System.out.println("count in =="+counter );
					//System.out.println("Id in first if "+ratings[i].getUserId() );
				}
				if(ratings[i].getUserId() != tempUserId) {
					counter=1;
					//must add a way to put array of size 1
					//System.out.println("Position in second if "+i );
					//System.out.println("Id in second if "+ratings[i].getUserId() );
					System.out.println("count in != "+counter );
					tempUserId=ratings[i].getUserId();
					
				}
			}
		
		for (int i=0; i<individualRatings.length;i++) {
			//System.out.println("b4 "+numRatingsByUser[i]);
			//System.out.println("user ratings : "+numRatingsByUser.length);
			individualRatings[i]= new Rating[numRatingsByUser[i]];
			//System.out.println("after "+numRatingsByUser[i]);
		}
				
		
		/*for (int i=0; i < 6; i++) {
			if(tempUserId == ratings[i].getUserId()) {
				
				numRatingsByUser++;
				System.out.println("id "+tempUserId);
				System.out.println("Array position " + i);
				System.out.println("total ratings "+numRatingsByUser);
			}
			else if (tempUserId != ratings[i].getUserId()) {
								
				tempUserId=ratings[i].getUserId();
				individualRatings[i] = new Rating [numRatingsByUser];	
				numRatingsByUser=0;
				System.out.println("Final length: " +individualRatings[i].length);
				System.out.println("New id " + tempUserId);
			}
			
		}
		
		for(int i=0; i<individualRatings.length;i++) {
			for (int j=0; j<individualRatings[i].length; j++) {
				if(i == ratings[j].getUserId()) {
				individualRatings[i][j] = ratings[i];
				}
			}	
		}*/
		return individualRatings;
	}
	
	/**
	 * 
	 * @param ratings
	 * @return the ammount of total users found in the rating file
	 */
	
	public static int countUsers(Rating[] ratings) {
		//At the moment i am assuming all the ratings for each user are grouped together  
		int tempUserId=ratings[0].getUserId();
		int counter=1;
		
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
		
		int [] similar= new int [similarUsers.length];
		
		for (int i = 0; i < similarUsers.length; i++) {
			double highest = 0;
			int highestIndex = 0;
			for (int j = 0; j < similarUsers[i].length; j++) {
				double similScore = similarUsers[i][j];
				if (similScore > highest) {
					highest = similScore;
					highestIndex = j+1;
				}
			}
			if(highest == 0) {
				similar[i] = -1;
			}else {
				similar[i] = highestIndex;
			}
		}
		return similar; 
	}
	
	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one
	 */
	public Movie [] recommend (int userId, int n) {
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
	
	public Movie [] recommend (int userId,int n, String genre) {
		// remove here to 
		Movie test= new Movie("place holder so a");
		Movie test2= new Movie(" movie array can be made");
	Movie [] recomended= {test,test2};
	
	return recomended;
	// here this was created to remove compiler errors
		
	}
	
}
