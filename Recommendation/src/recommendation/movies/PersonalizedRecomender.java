/**
 * 
 */
package recommendation.movies;
import recommendation.interfaces.*;

import java.util.HashMap;

import recommendation.fileio.*;
/**
 * @author Alex, Philip, Prince, Tian-su
 *
 */
public class PersonalizedRecomender implements IMovieRecommender {
	//PersonalizedRecommender 
	private double [][] similarities; // holds for each other user , like mostSimilarUser
	private HashMap <Integer,Integer> mostSimilarUser; // holds the most simlar userid based on person ratings
	private Rating [][] ratings; // holds each users rating for each movie they rated
	private Movie [] movies;

	public PersonalizedRecomender( Movie[] movies, Rating [] ratings ) {
		Movie [] moviesCopy= new Movie[movies.length];
		for (int i =0;i<movies.length;i++) {
			moviesCopy[i]=movies[i];
		}

		this.movies = moviesCopy;
		this.ratings = ratingByUser(ratings);
		this.similarities = similaritiesCalculator(ratings);
		this.mostSimilarUser = mostSimilarUser(this.similarities);

	}
	/**
	 * 
	 * @param ratings
	 * @return similarity rating to each other userID
	 */
	public static double[][] similaritiesCalculator(Rating[] ratings) {

		double[][] similaritiesFound = new double [countUsers(ratings)][ratings.length];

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

		Rating [] [] individualRatings = new Rating [countUsers(ratings)+1][];
		numRatingsByUser=countRatingsByUsers(ratings);


		for (int i=0; i<individualRatings.length;i++) {
			individualRatings[i]= new Rating[numRatingsByUser[i]];
		}
		int k=0;
		//System.out.println(ratings.length);
		for(int i=0; i<countUsers(ratings)+1; i++) {
			for(int j=0; j<individualRatings[i].length;j++) {
				individualRatings[ratings[k].getUserId()][j]=ratings[k];
				k++;				
				//individualRatings[ratings.getUserid][numRatingByUser]=ratings[i];		
			}
		} 

		//System.out.println(individualRatings.length);

		//..\\317-fall2017-sec1-6\\Recommendation\\datafiles\\sorted\\movies.csv

		return individualRatings;
	}




	public static int[] countRatingsByUsers(Rating [] ratings) {

		int numberUsers=countUsers(ratings);
		int [] ratingsByUsers= new int[numberUsers+1];


		for(int i=0;i<ratings.length;i++) {
			ratingsByUsers[ratings[i].getUserId()]++;

		}

		return ratingsByUsers;

	}

	/**
	 * 
	 * @param ratings
	 * @return the ammount of total users found in the rating file
	 */

	public static int countUsers(Rating[] ratings) {
		int tempUserId=ratings[0].getUserId();
		int counter=1;
		int LargestNum=0;

		for (int i=1; i<ratings.length;i++) {
			if (tempUserId != ratings[i].getUserId()) {
				counter++;
				LargestNum=ratings[i].getUserId();
			}
			tempUserId=ratings[i].getUserId();
		}
		return LargestNum;
	}

	/**
	 * 
	 * @param similarUsers
	 * @return most similar other userID for each userID
	 */
	private static HashMap <Integer,Integer> mostSimilarUser (double [][] similarUsers){

		//int [] similar= new int [similarUsers.length];
		HashMap <Integer,Integer> similar= new HashMap <Integer,Integer>();
		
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
			
				similar.put(i, highestIndex);
			
		}
		return similar; 
	}

	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one
	 */
	public Movie [] recommend (int userId, int n) {

		//int mostSimilar = this.mostSimilarUser[userId];
		int mostSimilar = mostSimilarUser.get(userId);
		Rating [] user1Movies = this.ratings[userId];
		Rating [] user2Movies = this.ratings[mostSimilar];

		/*Anything under here is just there to make sure the method works.
		 * The idea here is that we want to go through the Rating[] of both 
		 * users and find the top rated movies that user2 rated AND that 
		 * user1 has NOT RATED. I don't know how the Rating[][] looks like 
		 * or how it works, so I'm not sure how to approach this yet, but 
		 * I know that its really similar to how the recommend method works
		 * in the PopularRecommender class, so you can base yourself off how 
		 * that one works for this.
		 */




		Movie [] recommended = new Movie[n];

		return recommended;
		// here this was created to remove compiler errors
	}


	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one of specific genre
	 */

	public Movie [] recommend (int userId,int n, String genre) {

		/*
		 * Same thing here, but with the second recommend method from 
		 * Popular Recommender.
		 */
		// just call recommend() then do some other stuff with the genre
		Movie test= new Movie("place holder so a");
		Movie test2= new Movie(" movie array can be made");
		Movie [] recomended= {test,test2};

		return recomended;
		// here this was created to remove compiler errors

	}

}
