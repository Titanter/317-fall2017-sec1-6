import recommendation.movies.Movie;
import recommendation.movies.Rating;
import recommendation.movies.PopularRecommender;
/**
 * @author team6
 *
 */
public class RecommendationTest {
	
	
	
	public static void main (String [] args) {
		//trying to test the PopularRecommender Method 
		//String[] genre =  {"Adventure|Animation|Children|Comedy|Fantasy"};
		//String genre2 = "Comedy";
		Movie movie1 = new Movie("1,Toy Story (1995),Adventure|Animation|Children|Comedy|Fantasy");
		Movie movie2 = new Movie("2,Jumanji (1995),Adventure|Children|Fantasy");
		Movie movie3 = new Movie("3,Grumpier Old Men (1995),Comedy|Romance");
		Movie movie4 = new Movie("4,Waiting to Exhale (1995),Comedy|Drama|Romance");
		Movie movie5 = new Movie("5,Father of the Bride Part II (1995),Comedy");
		
		Rating rating1 = new Rating ("1,1,5");
		Rating rating2 = new Rating ("2,2,4");
		Rating rating3 = new Rating ("3,3,3");
		Rating rating4 = new Rating ("4,5,2");
		Rating rating5 = new Rating ("5,4,1");
		
		Rating [] r ={rating1,rating2,rating3,rating4,rating5};
		Movie [] m = {movie1,movie2,movie3,movie4,movie5} ;
		Movie [] sortingMovie = {movie3,movie2,movie4,movie1,movie5} ;
		Rating [] sortingRating ={rating3,rating2,rating4,rating1};
		
		PopularRecommender test = new PopularRecommender(r,m);
		
		//System.out.println();
		Movie [] test1 = test.recommend(5, 5);
		//Movie [] test2 = test.recommend(5, 5, genre2);
		for(int i=0; i<test1.length; i++) {
		//System.out.println(test1[i].getId());
		//System.out.println(test2[0].hasGenre(genre2));
		}
		PopularRecommender  Sorted = new PopularRecommender(sortingRating,sortingMovie);
		//Movie [] x =Sorted.testReturnSorted();
		Rating [] y = Sorted.testReturnSortedTwoPointOh();
		for (int i=0;i<sortingRating.length;i++) {
			System.out.println(y[i].getUserId());
		}
	
	}

}
