
import recommendation.movies.Rating;
/**
 * @author team6
 *
 */
public class RecommendationTest {
	
	
	
	public static void main (String [] args) {
		//trying to test the PopularRecommender Method 
		String[] genre =  {"Adventure|Animation|Children|Comedy|Fantasy"};
		
		Rating r = new Rating ("1","31",2);
		Movie m = new Movie ("Jaws",1990,"31",genre);
		PopularRecommender test = new PopularRecommender(r,m);
		
	}

}
