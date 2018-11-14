/**
 * 
 */
package recommendation.interfaces;

import java.util.ArrayList;

/**
 * @author 1334608
 *
 */
public interface IRecommender <T> 
{

	 ArrayList<T> recommend(int userId, int n);
	
}
