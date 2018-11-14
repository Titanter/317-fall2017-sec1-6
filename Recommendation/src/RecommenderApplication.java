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
import java.util.ArrayList;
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



			//PopularMovieRecommender	recommended = new PopularMovieRecommender(movies,rating); 
			IMovieRecommender recommended = new PopularMovieRecommender(movies,rating);
			System.out.println("Which type of Recommendation would you like? Popular or Personal.");
			String recType = reader.next();

			if (recType.equalsIgnoreCase("popular")) {

			}

			if (recType.equalsIgnoreCase("personal")) {
				//IMovieRecommender recommended = new PersonalizedRecommender(movies,rating);
				recommended= (IMovieRecommender) new PersonalizedRecommender<>(movies,rating);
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
					ArrayList<Movie> m = new ArrayList<Movie>();
					m=recommended.recommend(userId, numMovies);
					for(int i=0; i<m.size();i++) {
						System.out.println(m.get(i).getName());
					}
				}
				else
				{
					ArrayList<Movie> m = new ArrayList<Movie>();
					m=recommended.recommend(userId, numMovies);
					recommended.recommend(userId, numMovies, genreWanted);
					for(int i=0; i<m.size();i++) {
						System.out.println(m.get(i).getName());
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


			IRecommender<Book> popRecommended = new PopularRecommender<Book>(rating,books);
			//IMovieRecommender recommended = new PopularRecommender(rating,books);
			System.out.println("Which type of Recommendation would you like? Popular or Personal.");
			String recType = reader.next();

			if (recType.equalsIgnoreCase("popular")) {

			}

			if (recType.equalsIgnoreCase("personal")) {
				popRecommended=  new PersonalizedRecommender<>(books,rating);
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
				int numBook = reader.nextInt();


				ArrayList <Book> b =new ArrayList<Book>();
				b=popRecommended.recommend(userId, numBook);

				//for(int i=0; i<b.size();i++) {
				//	System.out.println(b.get(i).getName());
				//}
				for (Book s2 : b) 
				{
					System.out.println(s2.getName());
				}
			}
		}
	}
}

