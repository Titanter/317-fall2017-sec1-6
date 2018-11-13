/**
 * 
 */
package recommendation.movies;

import recommendation.interfaces.IRecommender;

/**
 * @author 1334608
 *
 */
public interface IMovieRecommender extends IRecommender<Movie> 
{

	Movie [] recommend(int userId, int n);
	Movie [] recommend(int userId,int n, String genre);	
	
}
