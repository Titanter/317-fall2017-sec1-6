/**
 * This is the main class for our Recommendation Application
 */

/**
 * @author Philip & Alex
 *
 */

import recommendation.interfaces.*;
import recommendation.movies.*;
import recommendation.fileio.MovieLensFileReader;
import java.io.IOException;
import java.util.Scanner;

public class RecommenderApplication  
{

	/**
	 * @param args
	 */
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Scanner reader = new Scanner (System.in);
		System.out.println("Please enter the path to your movies file." );
		String moviePath = reader.next();
		Movie [] movies ;
		try 
		{
			movies = MovieLensFileReader.loadMovies(moviePath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new IllegalArgumentException("Invalid movie path entered.");
		}
		//System.out.println(movies[0].getName());
		System.out.println("Please enter the path to your ratings file.");
		String ratingsPath = reader.next();
		Rating [] rating;
		try 
		{
			rating = MovieLensFileReader.loadRatings(ratingsPath);
			//similaritiesCreator(rating);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new IllegalArgumentException("Invalid ratings path entered.");
		}
		
		
		
		System.out.println("Which type of Recommendation would you like? Popular or Personal.");
		String recType = reader.next();
		
		//if (recType.equalsIgnoreCase("popular")) {
		//PopularRecommender popRecommendations= new PopularRecommender(rating,movies);
		//}
		
		//if (recType.equalsIgnoreCase("personal")) {
		PersonalizedRecomender persRecommendations= new PersonalizedRecomender(movies,rating);
		//} 
		IMovieRecommender recommended = new PopularRecommender(rating,movies);
		
		int userId = 0;
		while(true) 
		{
			System.out.println("Which genre of movie would you like to watch?");
			String genreWanted = reader.next();
			
			System.out.println("Please enter a user ID  or a negative number to quit.");
			
			userId = reader.nextInt();
			if(userId < 0) 
			{
					return;
			}
			System.out.println("Please enter the number of movies you want recommended.");
			int numMovies = reader.nextInt();
			
			if (genreWanted.equals("ALL")) 
			{
				System.out.println(recommended.recommend(userId, numMovies));
			}
			else
			{
				System.out.println(recommended.recommend(userId, numMovies, genreWanted));
			}
			
		
			
		}
	}
}
