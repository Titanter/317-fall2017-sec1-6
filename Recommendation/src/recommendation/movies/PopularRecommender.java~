package recommendation.movies;
import recommendation.movies.Movie;
import recommendation.movies.Rating;

public class PopularRecommender{
	
	private Movie [] movies ;
	private Rating [] ratings ;
	
	
	//setting the two fields so the constructor can assign them a value 
	public PopularRecommender(Rating [] rate, Movie [] movie) {
	
		//Ratings copy
		Rating []  newRate = new Rating [rate.length];
		for (int i=0;i<rate.length;i++) {
			newRate[i] = rate[i]; 
		}
		
		//sorting algorithm to sort the Rating, and initialize it to the Rating attribute 
		for (int i =0; i<rate.length; i++) {
			Rating rating ;
			for (int j=i+1;j<newRate.length;j++) {
			if (newRate[i].getRating() > newRate[j].getRating()) {
				//this will assign the rating to the rate variable 
				rating = newRate[i];
				newRate[i] = newRate [j];
				newRate[j] = rating;
				}	
			}
		this.ratings=newRate;
		}
		
		
		// movie Copy
		Movie []  newMovie = new Movie [movie.length];
		for (int i=0;i<movie.length;i++) {
			newMovie[i] = movie[i]; 
		}
		
		
		for (int i =0; i<rate.length; i++) {
			String movieID = rate[i].getMovieId();
			for (int j=0;j < newMovie.length;j++ ) {
				String movieID2 = newMovie[j].getId();
				if (movieID.equals(movieID2)) {
					Movie temp = newMovie[i];
					newMovie[i] = newMovie[j];
					newMovie[j] = temp;
				}
			}
		}
		this.movies=newMovie;
	}
	
	
	/**
	 * 
	 * @param userid User's ID member
	 * @param n amount of movies user wants recommended
	 * @return a Movie[] An array of Movies that the user hasn't rated yet
	 */
	public Movie[] recommend(String userid, int n) {

		
		int ratedCount = 0;
		int ratedCounter = 0;
		int unratedCount = 0;
		
		Movie [] movies = this.movies;
		Rating [] ratings = this.ratings;
		
		for(int i = 0; i < ratings.length; i++) {
			String ratingId = ratings[i].getUserId();
			if(userid.equals(ratingId)) {
				ratedCount++;
			}
		}
		
		Rating[] ratedMovies = new Rating[ratedCount];
		
		for(int i = 0; i < ratings.length; i++) {
			String ratingId = ratings[i].getUserId();
			if(userid.equals(ratingId)) {
				ratedMovies[ratedCounter] = ratings[i];
				ratedCounter++;
			}
		}
		
		for(int i = 0; i < movies.length; i++) {
			String movieId = movies[i].getId();
			boolean notRated = true;
			for(int j = 0; j < ratedMovies.length; j++) {
				String ratedMovieId = ratedMovies[j].getMovieId();
				if(movieId.equals(ratedMovieId)) {
					notRated = false;
				}
			}
			if(notRated == true) {
				unratedCount++;
			}
		}
		
		Movie[] returnedMovie = new Movie[0];
		
		if(unratedCount >= n) {
			
			Movie[] TopMovies = new Movie[n];
			int count = 0; 
			
			while (count < TopMovies.length) {
				for(int i = 0; i < movies.length; i++) {
					String movieId = movies[i].getId();
					boolean notRated = true;
					for(int j = 0; j < ratedMovies.length; j++) {
						String ratedMovieId = ratedMovies[j].getMovieId();
						if(movieId.equals(ratedMovieId)) {
							notRated = false;
						}
					}
					if(notRated == true) {
						TopMovies[count] = movies[i];
						count++;
					}
					if(count == TopMovies.length) {
						break;
					}
				}
			}
			
			returnedMovie = TopMovies;
			
		}else if(unratedCount < n) {
			
			Movie[] TopMovies = new Movie[unratedCount];
			int count = 0; 
			
			while (count < TopMovies.length) {
				for(int i = 0; i < movies.length; i++) {
					String movieId = movies[i].getId();
					boolean notRated = true;
					for(int j = 0; j < ratedMovies.length; j++) {
						String ratedMovieId = ratedMovies[j].getMovieId();
						if(movieId.equals(ratedMovieId)) {
							notRated = false;
						}
					}
					if(notRated == true) {
						TopMovies[count] = movies[i];
						count++;
					}
					if(count == TopMovies.length) {
						break;
					}
				}
			}
			
			returnedMovie = TopMovies;
			
		}
		
		return returnedMovie;
		
	}
	
	/**
	 * 
	 * @param userid User's ID member
	 * @param genre A movie's genre
	 * @returnAn Movie [] array of Movies that matches the user's given genre
	 */
	
public Movie[] recommend(String userid, String genre) {
		
		int genreCount = 0;
		
		Movie[] movies = this.movies;
		
		for(int i = 0; i < movies.length; i++) {
			String movieId = movies[i].getId();
			if(userid.equals(movieId)) {
				if(movies[i].hasGenres(genre)) {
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
				if(movies[i].hasGenres(genre)) {
					GenreMovies[count] = movies[i];
					}
				}
			}
		count++;
		}
		
		return GenreMovies;
		
	}
}
