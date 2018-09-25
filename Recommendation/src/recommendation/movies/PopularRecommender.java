package recommendation.movies;
import recommendation.movies.Movie;
import recommendation.movies.Rating;

public class PopularRecommender{
	
	private Movie movies ;
	private Rating ratings ;
	
	
	//setting the two fields so the constructor can assign them a value 
	public PopularRecommender(Rating  rate, Movie  movie) {
		this.ratings = rate ;
		this.movies = movie ;
		
		
	}
	
	//helper Method getAverage Rating movie 
	public double getAverageRatingMovie() {
		//get the movie ID 
		double average =0.0 ;
		String movieId = this.movies.getId();
		String s = this.ratings.getUserId(); 
		int evaluation = 0 ;  //to count the number of rated movies 
		
		// trying to compare it with the Movie ID in the rating 
		if (movieId.equals(s)){
			//going inside the for loop if the movie id is the same
			for (int i=0;i<this.ratings.getRating();i++) {
				//adding all the rating of the movie inside the average variable 
				average += PopularRecommender.this.ratings.getRating() ;
				//evaluating the number of rating that this movie has 
				evaluation++;
			}
			
			average = average/evaluation ;
		
		}
		//return the average of the movie that the user has called the method on
		return average;
	}

	
	
	
	
	public Movie[] recommend(String userid, int n) {

		
		int ratedCount = 0;
		
		Movie [] movies = this.movies;
		Rating [] ratings = this.ratings;
		
		for(int i = 0; i < ratings.length; i++) {
			String ratingId = ratings[i].getUserId();
			if(userid.equals(ratingId)) {
				String movieId = movies[i].getId();
				String rMovieId = ratings[i].getMovieId();
				if(!(movieId.equals(rMovieId))) {
					ratedCount++;
				}
			}
		}
		
		Movie[] returnedMovie = new Movie[0];
		
		if(ratedCount >= n) {
			
			Movie[] TopMovies = new Movie[n];
			int count = 0;
			
			while(count < n) {
			
			for(int i = 0; i < ratings.length; i++) {
				String ratingId = ratings[i].getUserId();
				if(userid.equals(ratingId)) {
					String movieId = movies[i].getId();
					String rMovieId = ratings[i].getMovieId();
					if(!(movieId.equals(rMovieId))) {
						TopMovies[count] = movies[i];
						}
					}
				}
			count++;
			}
			returnedMovie = TopMovies;
		}else if(ratedCount < n) {
			
			Movie[] TopMovies = new Movie[ratedCount];
			int count = 0;
			
			while(count < ratedCount) {
			
			for(int i = 0; i < ratings.length; i++) {
				String ratingId = ratings[i].getUserId();
				if(userid.equals(ratingId)) {
					String movieId = movies[i].getId();
					String rMovieId = ratings[i].getMovieId();
					if(!(movieId.equals(rMovieId))) {
						TopMovies[count] = movies[i];
						}
					}
				}
			count++;
			}
			returnedMovie = TopMovies;
		}
		return returnedMovie;
	}
public Movie[] recommend(String userid, String genre) {
		
		int genreCount = 0;
		
		Movie[] movies = this.movies;
		
		for(int i = 0; i < movies.length; i++) {
			String movieId = movies[i].getId();
			if(userid.equals(movieId)) {
				if(movies[i].hasGenre(genre)) {
					genreCount++;
				}
			}
		}
		
		Movie[] GenreMovies = new Movie[genreCount];
		int count = 0;
		
		while(count < genreCount) {
		
		for(int i = 0; i < movies.length; i++) {
			String movieId = movies[i].getId();
			if(userid.equals(movieId)) {
				if(movies[i].hasGenre(genre)) {
					GenreMovies[count] = movies[i];
					}
				}
			}
		count++;
		}
		
		return GenreMovies;
		
	}
	
}