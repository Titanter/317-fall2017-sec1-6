/**
 * MovieTest to test methods in movie class
 * @author Alex Bellerive & Philip Maglieri
 */
import recommendation.movies.Movie;
import recommendation.interfaces.Item;

public class MovieTest {
	/**
	 * 
	 * hardcoded some values to test the method calls since
	 * no file i/o yet
	 */
	public static void main(String[] args) {
		
		String Movie1 = ("11,American President%2C The (1995),Comedy|Drama|Romance");
		String Movie2 = ("1,Toy Story (1995),Adventure|Animation|Children|Comedy|Fantasy");
		String Movie3 = ("1,Toy Story ,Adventure|Animation|Children|Comedy|Fantasy");
		 
		
		Movie test1 = new Movie (Movie1);
		Movie test2 = new Movie (Movie2);
		Movie test3 = new Movie (Movie3);

		if (test2.getName().equals("Toy Story")) {
			System.out.println("Name: Pass");
		}		
		else {
			System.out.println("Name: fail");
		}
		//Supposed to be Fail
		if (!(test2.getName().equals("Toy narrative"))) {
			System.out.println("Name: fail");
		}


		if (test2.getYear() == 1995) {
			System.out.println("Year: Pass");
		}
		else {
			System.out.println("Year: Fail");
		}
		//Supposed to be fail
		if (!(test2.getYear() == 1905)) {
			System.out.println("Year: Fail");
		}
		
		if (test2.getId().equals("1")) {
			System.out.println("Id: Pass");
		}
		else {
			System.out.println("Id: fail" );
		}
		if (!(test2.getId().equals("32"))) {
			System.out.println("Id: Fail");
		}
		
		String genresArray= "Adventure|Animation|Children|Comedy|Fantasy";
		String [] genres = genresArray.split("[|]");
		System.out.println(genres[0]);
		
		for (int i =0; i<genres.length;i++) {
			if(test2.getGenre()[i].equals( genres[i])) {
				System.out.println("Genre at " +i + " : Pass"); 				
			}
			else {
				System.out.println("Genre: Fail");
			}
		}
		
		boolean result = test1.hasGenre("Comedy");
		boolean result2 = test1.hasGenre("Horror");
		if (result) 
		{
			System.out.println("Has result: Pass");
		}
		else System.out.println("Has result: Fail");
		
		if (result2) 
		{
			System.out.println("Has result: Pass");
		}
		//Supposed to be fail
		else System.out.println("Has result: Fail");
			
		System.out.println("This next line is supposed to crash the constructor");
		String constructorCrash = ("42 The Best Movie Ever (2018),Comedy|Action|Adventure");
		Movie testFail = new Movie (constructorCrash);
	}
	
	
}
