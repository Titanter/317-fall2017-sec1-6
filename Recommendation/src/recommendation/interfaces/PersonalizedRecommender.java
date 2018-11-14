/**
 * 
 */
package recommendation.interfaces;

import java.util.ArrayList;
import java.util.HashMap;
//import recommendation.movies.Movie;
import recommendation.movies.Rating;

/**
 * @author 1733565
 *
 */
public class PersonalizedRecommender <T extends Item> implements IRecommender<T> {
	private double [][] similarities; // holds for each other user , like mostSimilarUser
	private HashMap <Integer,Integer> mostSimilarUser; // holds the most similar userid based on person ratings
	private HashMap<Integer, ArrayList<Rating>> ratings; // holds each users rating for each movie they rated
	private ArrayList <T> type;
	

	public PersonalizedRecommender  ( T[] item, Rating [] ratings ) {
		this.ratings = ratingByUser(ratings);
		ArrayList <T>  itemCopy= new ArrayList<T>();
		for (int i =0;i<item.length;i++) {
			itemCopy.add(item[i]);
		}
		this.type = itemCopy;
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
	public static HashMap<Integer, ArrayList<Rating>> ratingByUser(Rating [] ratings){
		HashMap<Integer, ArrayList<Rating>> individualRatings = new HashMap<Integer, ArrayList<Rating>>();
		int j=1;
		for(int i=0; i< ratings.length;i++) {
			ArrayList<Rating> userRatings = new ArrayList<Rating>();
			//for(; ratings[i].getUserId() == ratings[j].getUserId() ;j++) {
				userRatings.add(ratings[i]);
			//}
			individualRatings.put(i, userRatings);
		}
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
	 * @return the amount of total users found in the rating file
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
	 * 
	 * @param userId
	 * @param n
	 * @return
	 */
	public ArrayList<T> recommend (int userId, int n) {
		// this if was added so the app doesnt crash if the id does not exist
		if (mostSimilarUser.get(userId)==null)
		{
			ArrayList<T>  recommended = new ArrayList<T>();
			return recommended;
		}
		int mostSimilar = mostSimilarUser.get(userId);

		if (mostSimilar == -1) {
			ArrayList<T>  recommended = new ArrayList<T>();
		
			return recommended;
		}

		ArrayList<Rating> user1Movies = this.ratings.get(userId);
		ArrayList<Rating> user2Movies = this.ratings.get(mostSimilar);
		int ratedCount = 0;

		for (int i = 0; i < user1Movies.size(); i++) {
			for (int j = 0; j < user2Movies.size(); j++) {
				if (user1Movies.get(i).getMovieId() == user2Movies.get(j).getMovieId()) {
					user2Movies.set(j, new Rating("-1,-1,1"));
					ratedCount++;
				}
			}
		}


		int unratedCount = user2Movies.size() - ratedCount;

		ArrayList <T> returnedItem = new ArrayList<T>();


		if(unratedCount >= n) {

			ArrayList <T> recommended = new ArrayList<T>();
			int count = 0;

			for (int i = 0; i < user2Movies.size(); i++) {
				if(user2Movies.get(i).getMovieId() != -1) {
					for (int j = 0; j < this.type.size(); j++) {
						if(user2Movies.get(i).getMovieId() == this.type.get(j).getId()) {
							recommended.add (this.type.get(j));
							count++;
						}
					}
				}
				if(count == n) {
					break;
				}
			}

			returnedItem = recommended;

		}else if (unratedCount < n) {

			ArrayList<T> recommended = new ArrayList<T>();
			int count = 0;

			for (int i = 0; i < user2Movies.size(); i++) {
				if(user2Movies.get(i).getMovieId() != -1) {
					for (int j = 0; j < this.type.size(); j++) {
						if(user2Movies.get(i).getMovieId() == this.type.get(j).getId()) {
							recommended.add(type.get(j));
							count++;
						}
					}
				}
				if(count ==unratedCount) {
					break;
				}
			}

			returnedItem = recommended;

		}

		return returnedItem;

	}

}
