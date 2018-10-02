package recommendation.movies;
import recommendation.movies.Movie;
import recommendation.movies.Rating;
<<<<<<< HEAD
public class PopularRecommender {
 
 private Movie[] movies0;
 private Rating[] ratings0;
 
 public Movie[] recommend(String userid, int n) {
  
  int ratedCount = 0;
  
  Movie[] movies = this.movies0;
  Rating[] ratings = this.ratings0;
  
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
  
  Movie[] movies = this.movies0;
  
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
 //done
 
=======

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
	
>>>>>>> 11c777e2ba5b6405b133315cd3b382b3d194b632
}