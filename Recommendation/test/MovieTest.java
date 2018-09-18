import recommendation.movies.Movie;
import recommendation.interfaces.Item;

public class MovieTest {

	public static void main(String[] args) {
		String Movie1= ("11,American President%2C The (1995),Comedy|Drama|Romance");
		String Movie2 =("1,Toy Story (1995),Adventure|Animation|Children|Comedy|Fantasy");
		String Movie3 =("1,Toy Story ,Adventure|Animation|Children|Comedy|Fantasy");
		 
		Movie test1 = new Movie (Movie1);
		Movie test2 = new Movie (Movie2);
		Movie test3 = new Movie (Movie3);
		
		if (test2.getName().equals("Toy Story")) {
			System.out.println("Name: Pass");
		}
		else {
			System.out.println("Name: fail");
		}
		
		if (test2.getYear() == 1995) {
			System.out.println("Year: Pass");
		}
		else {
			System.out.println("Year: Fail");
		}
		
		if (test2.getId().equals("1")) {
			System.out.println("Id: Pass");
		}
		else {
			System.out.println("Id: fail" );
		}
		
		String genresArray= "Adventure|Animation|Children|Comedy|Fantasy";
		String [] genres = genresArray.split("[|]");
		
		for (int i =0; i<genres.length;i++) {
			if(test2.getGenre()[i].equals( genres[i])) {
				System.out.println("Genre: Pass"); 				
			}
			else {
				System.out.println("Genre: Fail");
			}
			
			
		}
		
		
			

	}


}
