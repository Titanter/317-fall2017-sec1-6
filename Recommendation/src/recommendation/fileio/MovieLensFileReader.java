/**
 * This class is used to load movies and ratings from a file. 
 * 
 */
package recommendation.fileio;
import recommendation.movies.*;

import java.io.IOException;
import java.nio.*;
import java.nio.file.*;
import java.util.List;

/**
 * @author Alex Bellerive & Philip Maglieri
 * @version 10/2/2018
 */
public class MovieLensFileReader 
{
	
	public static Movie[] loadMovies (String path) throws IOException
	{
		Path pathSrc = Paths.get(path);
		List<String> lines = Files.readAllLines(pathSrc);
		lines.remove(0);
		//List <String>lines2=lines.remove(0);
		
		int numLines  = lines.size();
		Movie[] moviesFound = new Movie[numLines];
		
		for (int i = 0; i < moviesFound.length; i++ ) 
		{
		 moviesFound[i] = new Movie(lines.get(i));
		}
		
		return moviesFound;
	}
	
	public static Rating[] loadRatings(String path) throws IOException
	{
		Path pathSrc = Paths.get(path);
		List<String> lines = Files.readAllLines(pathSrc);
		lines.remove(0);
		int numLines = lines.size();
		Rating[] RatingsFound = new Rating[numLines];
		
		for (int i = 0; i < RatingsFound.length; i++ ) 
		{
			RatingsFound[i] = new Rating(lines.get(i));
		}
		
		return RatingsFound;
	}
}
