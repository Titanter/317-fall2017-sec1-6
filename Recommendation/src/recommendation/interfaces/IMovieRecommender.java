/**
 * 
 */
package recommendation.interfaces;
import recommendation.movies.*;

/**
 * @author Alex
 *
 */
public interface IMovieRecommender {
	
	Movie [] recommend(int userId, int n);
	Movie [] recommend(int userId,int n, String genre);
	
	
	

}
