/**
 * 
 */
package recommendation.fileio;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import recommendation.book.*;
import recommendation.movies.Rating;
/**
 * @author Alex Bellerive
 *
 */
public class GoodReadsFileReader {

	public  static Book [] loadBooks(String path) throws IOException {
		Path pathSrc = Paths.get(path);
		List<String> lines = Files.readAllLines(pathSrc);
		lines.remove(0);
		
		int numLines  = lines.size();
		Book [] Books = new Book [numLines];
		
		for (int i = 0; i < Books.length; i++ ) 
		{
			Books[i] = new Book(lines.get(i));
		}
		return Books;

	}

	public  static Rating [] loadRatings(String path) throws IOException {
		
		Path pathSrc = Paths.get(path);
		List<String> lines = Files.readAllLines(pathSrc);
		lines.remove(0);
		int numLines = lines.size();
		Rating[] RatingsFound = new Rating[numLines];
		
		for (int i = 0; i < RatingsFound.length; i++ ) 
		{
			RatingsFound[i] = new Rating(lines.get(i));
		}
		RatingsFound=sortRating(RatingsFound);
		return RatingsFound;

	}
	//Sorts the book ratings by the user id 
	private static Rating [] sortRating (Rating [] rate) {

			Rating []  newRate = new Rating [rate.length];
			for (int i=0;i<rate.length;i++) {
				newRate[i] = rate[i]; 
			}

			//Sorts ratings [] by rating
			for (int i =0; i<rate.length; i++) {
				Rating rating ;
				for (int j=i+1;j<newRate.length;j++) {
					if (newRate[i].getUserId() > newRate[j].getUserId()) {
						//this will assign the rating to the rate variable 
						rating = newRate[i];
						newRate[i] = newRate [j];
						newRate[j] = rating;
					} 
				}
			}
			return newRate;
	}
}
