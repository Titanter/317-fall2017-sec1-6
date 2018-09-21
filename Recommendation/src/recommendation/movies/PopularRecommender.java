package recommendation.movies;
import recommendation.movies.Movie;
import recommendation.movies.Rating;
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
 
}