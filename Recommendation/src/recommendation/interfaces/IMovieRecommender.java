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
	
	Movie [] recommended(int userId, int n);
	Movie [] recommended(int userId,int n, String genre);
	
	
	

}
