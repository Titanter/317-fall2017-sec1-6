/**
 * 
 */
package recommendation.interfaces;
import recommendation.movies.*;
import java.util.ArrayList;

/**
 * @author Alex
 *
 */
public interface IMovieRecommender extends IRecommender<Movie>
{
	
	ArrayList<Movie> recommend(int userId, int n);
	ArrayList<Movie> recommend(int userId,int n, String genre);	

}
