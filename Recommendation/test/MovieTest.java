/**
 * MovieTest to test methods in movie class
 * @author Alex Bellerive & Philip Maglieri
 */
import recommendation.movies.Movie;
import recommendation.interfaces.Item;

import java.io.IOException;

import recommendation.fileio.*;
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
		String Movie4 = ("29,City of Lost Children%2C The (Cité des enfants perdus%2C La) (1995),Adventure|Drama|Fantasy|Mystery|Sci-Fi");
		 
		
		Movie test1 = new Movie (Movie1);
		Movie test2 = new Movie (Movie2);
		Movie test3 = new Movie (Movie3);
		Movie test4 = new Movie (Movie4);
		
		//System.out.println(test4.getName());
		//System.out.println(test4.getYear());
		
		
		System.out.println(test1.toRawString());
		Movie[] moviesToSave = new Movie[] {test1,test2,test3,test4};
		try {
			ItemSave.saveToFile(moviesToSave,"movies2.csv", "movieid,titles,genres");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
		
		if (test2.getId() == 1) {
			System.out.println("Id: Pass");
		}
		else {
			System.out.println("Id: fail" );
		}
		if (!(test2.getId()== 1)) {
			System.out.println("Id: Fail");
		}
		
		String genresArray= "Adventure|Animation|Children|Comedy|Fantasy";
		String [] genres = genresArray.split("[|]");
		//System.out.println(genres[0]);
		
		for (int i =0; i<genres.length;i++) {
			if(test2.getGenres()[i].equals( genres[i])) {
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
