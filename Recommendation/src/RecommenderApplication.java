/**
 * This is the main class for our Recommendation Application
 */

/**
 * @author Philip & Alex
 *
 */

import recommendation.interfaces.*;
import recommendation.book.*;
import recommendation.movies.*;
import recommendation.fileio.*;
import java.io.IOException;
import java.util.Scanner;

public class RecommenderApplication  
{

	/**
	 * @param args
	 */
	public static void main(String[] args) 
	{
		Scanner reader = new Scanner(System.in);
		System.out.println("Enter if you want a movie or book");
		String type = reader.next();
		//If its a movie 
		if(type.equalsIgnoreCase("movie")) {

			// TODO Auto-generated method stub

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




		IMovieRecommender recommended = new PopularMovieRecommender(rating,movies);
		System.out.println("Which type of Recommendation would you like? Popular or Personal.");
		String recType = reader.next();

		if (recType.equalsIgnoreCase("popular")) {

		}

		if (recType.equalsIgnoreCase("personal")) {
			recommended= new PersonalizedRecomender(movies,rating);
		} 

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
					Movie[] m=recommended.recommend(userId, numMovies);
					for(int i=0; i<m.length;i++) {
						System.out.println(m[i].getName());
					}
				}
				else
				{
					Movie[] m=recommended.recommend(userId, numMovies);
					recommended.recommend(userId, numMovies, genreWanted);
					for(int i=0; i<m.length;i++) {
						System.out.println(m[i].getName());
					}
				}
			}
		}
	
		//If its a Book  
		else if (type.equalsIgnoreCase("book")) {

			System.out.println("Please enter the path to your book file." );
			String bookPath = reader.next();
			Book [] books ;
			try 
			{
				books = GoodReadsFileReader.loadBooks(bookPath);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				throw new IllegalArgumentException("Invalid book path entered.");
			}
			
			System.out.println("Please enter the path to your ratings file.");
			String ratingsPath = reader.next();
			Rating [] rating;
			try 
			{
				rating = GoodReadsFileReader.loadRatings(ratingsPath);
				//similaritiesCreator(rating);
			} 
			catch (IOException e) {
				// TODO Auto-generated catch block
				throw new IllegalArgumentException("Invalid ratings path entered.");

			}
			IMovieRecommender recommended = new PopularRecommender(rating,books);
			System.out.println("Which type of Recommendation would you like? Popular or Personal.");
			String recType = reader.next();

			if (recType.equalsIgnoreCase("popular")) {

			}

			if (recType.equalsIgnoreCase("personal")) {
				recommended= new PersonalizedRecomender(books,rating);
			} 

				int userId = 0;
				while(true) 
				{

					System.out.println("Please enter a user ID  or a negative number to quit.");
					userId = reader.nextInt();
					if(userId < 0) 
					{
						return;
					}
					System.out.println("Please enter the number of books you want recommended.");
					int numMovies = reader.nextInt();
				}
			
			
		}
		

	}
	
}

