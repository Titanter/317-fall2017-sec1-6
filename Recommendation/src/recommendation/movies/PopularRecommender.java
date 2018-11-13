package recommendation.movies;
import recommendation.movies.Movie;
import java.util.ArrayList;
/** 
 * @author Prince
 */
import recommendation.movies.Rating;
import recommendation.interfaces.*;

public class PopularRecommender implements IMovieRecommender {

	private Movie [] movies ;
	private Rating [] ratings ;


	//setting the two fields so the constructor can assign them a value 
	public PopularRecommender(Rating [] rate, Movie [] movie) {

		//Ratings copy
		Rating []  newRate = new Rating [rate.length];
		for (int i=0;i<rate.length;i++) {
			newRate[i] = rate[i]; 
		}

		//Sorts ratings [] by rating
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

		// Sorts movie [] by movie id
		for (int i =0; i<newMovie.length; i++) {
			int movieID = newMovie[i].getId();
			for (int j=i+1;j < newMovie.length;j++ ) {
				int movieID2 = newMovie[j].getId();
				if (movieID > movieID2) {
					Movie temp = newMovie[i];
					newMovie[i] = newMovie[j];
					newMovie[j] = temp;
				}
			}
		}
		this.movies=newMovie;
	}
	
	
	public Movie [] testReturnSorted() {
		return this.movies;
	}
	
	public Rating [] testReturnSortedTwoPointOh() {
		return this.ratings;
	}


	/**
	 * 
	 * @param userid User's ID member
	 * @param n amount of movies user wants recommended
	 * @return a Movie[] An array of Movies that the user hasn't rated yet
	 */
	@Override
	public ArrayList<Movie> recommend(int userid, int n) {
		int ratedCount = 0;
		int ratedCounter = 0;
		int unratedCount = 0;
		Movie [] movies = this.movies;
		Rating [] ratings = this.ratings;
		for(int i = 0; i < ratings.length; i++) {
			int ratingId = ratings[i].getUserId();
			if(userid == ratingId) {
				ratedCount++;
			}
		}
		Rating[] ratedMovies = new Rating[ratedCount];
		for(int i = 0; i < ratings.length; i++) {
			int ratingId = ratings[i].getUserId();
			if(userid == ratingId) {
				ratedMovies[ratedCounter] = ratings[i];
				ratedCounter++;
			}
		}
		for(int i = 0; i < movies.length; i++) {
			int movieId = movies[i].getId();
			boolean notRated = true;
			for(int j = 0; j < ratedMovies.length; j++) {
				int ratedMovieId = ratedMovies[j].getMovieId();
				if(movieId == ratedMovieId) {
					notRated = false;
				}
			}
			if(notRated == true) {
				unratedCount++;
			}
		}
		ArrayList<Movie> returnedMovie = new ArrayList<Movie>();
		if(unratedCount >= n) {
			ArrayList<Movie> TopMovies = new ArrayList<Movie>();
			int count = 0; 
			while (count < n) {
				for(int i = 0; i < movies.length; i++) {
					int movieId = movies[i].getId();
					boolean notRated = true;
					for(int j = 0; j < ratedMovies.length; j++) {
						int ratedMovieId = ratedMovies[j].getMovieId();
						if(movieId == ratedMovieId) {
							notRated = false;
						}
					}
					if(notRated == true) {
						TopMovies.set(count, movies[i]);
						count++;
					}
					if(count == n) {
						break;
					}
				}
			}
			returnedMovie = TopMovies;
		}else if(unratedCount < n) {
			ArrayList<Movie> TopMovies = new ArrayList<Movie>();
			int count = 0; 
			while (count < unratedCount) {
				for(int i = 0; i < movies.length; i++) {
					int movieId = movies[i].getId();
					boolean notRated = true;
					for(int j = 0; j < ratedMovies.length; j++) {
						int ratedMovieId = ratedMovies[j].getMovieId();
						if(movieId == ratedMovieId) {
							notRated = false;
						}
					}
					if(notRated == true) {
						TopMovies.set(count, movies[i]);
						count++;
					}
					if(count == unratedCount) {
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
	@Override
	public ArrayList<Movie> recommend(int userid, int n, String genre) {

		int genreCount = 0;

		Movie[] movies = this.movies;

		for(int i = 0; i < movies.length; i++) {
			int movieId = movies[i].getId();
			if(userid == movieId) {
				if(movies[i].hasGenre(genre)) {
					genreCount++;
				}
			}
		}

		ArrayList<Movie> GenreMovies = new ArrayList<Movie>();
		int count = 0;

		while(count < genreCount) {

			for(int i = 0; i < movies.length; i++) {
				int movieId = movies[i].getId();
				if(userid == movieId) {
					if(movies[i].hasGenre(genre)) {
						GenreMovies.set(count, movies[i]);
					}
				}
			}
			count++;
		}

		return GenreMovies;

	}
}
