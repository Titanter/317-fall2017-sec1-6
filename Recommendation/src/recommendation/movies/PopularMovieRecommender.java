/**
 * 
 */

package recommendation.movies;
import java.util.ArrayList;

import recommendation.interfaces.IMovieRecommender;
import recommendation.interfaces.Item;
import recommendation.interfaces.PopularRecommender;
/**
 * @author 1733565
 *
 */
public class PopularMovieRecommender extends PopularRecommender <Movie>  implements IMovieRecommender  {
	
	public PopularMovieRecommender (Movie [] movies, Rating [] ratings) {
		
		
		super(ratings,movies);
		
	}
	/**
	 * @param int userId, int n
	 * @return the Movie[] of size [n] if not enough movies it returns a smaller one of specific genre
	 */
	public ArrayList<Movie> recommend(int userId,int n, String genre){

			
		ArrayList <Movie> recommendedMovie = super.recommend(userId, n);
			int genreCount = 0;
			
			for (int i = 0; i < recommendedMovie.size(); i++) {
				String[] genres = recommendedMovie.get(i).getGenres();
				for (int j = 0; j < genres.length; j++) {
					if(genres[j].equals(genre)) {
						genreCount++;
					}
				}
			}
			
			ArrayList<Movie> returnedMovie = new ArrayList<Movie>();
			
			if (genreCount >= n) {
				
				ArrayList<Movie> recommended = new ArrayList<Movie>();
				int count = 0;
				
				for (int i = 0; i < recommendedMovie.size(); i++) {
					String[] genres = recommendedMovie.get(i).getGenres();
					for (int j = 0; j < genres.length; j++) {
						if(genres[j].equals(genre)) {
							recommended.set(count, recommendedMovie.get(i)) ;
							count++;
						}
					}
					if(count == n) {
						break;
					}
				}
				
				returnedMovie = recommended;
				
			} else if (genreCount <= n) {
				
				ArrayList<Movie> recommended = new ArrayList<Movie>();
				int count = 0;
				
				for (int i = 0; i < recommendedMovie.size(); i++) {
					String[] genres = recommendedMovie.get(i).getGenres();
					for (int j = 0; j < genres.length; j++) {
						if(genres[j].equals(genre)) {
							recommended.set(count, recommendedMovie.get(i));
							count++;
						}
					}
					//Tian-su what should this count be equal to? because in the other recommend it is unratedCount
					if(count == recommended.size()) {
						break;
					}
				}
				
				returnedMovie = recommended;
				
			}
		
			return returnedMovie;
		

	}
	
}
