/**
 * 
 */
import java.io.IOException;

import recommendation.book.Book;
import recommendation.movies.Movie;
import recommendation.movies.Rating;
import recommendation.fileio.*;
/**
 * @author Alex Bellerive
 *
 */
public class BookTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		String Book1 =("1,2767052,2767052,2792775,272,439023483,9780000000000,Suzanne Collins,2008,The Hunger Games,The Hunger Games (The Hunger Games%2C #1),eng,4.34,4780653,4942365,155254,66715,127936,560092,1481305,2706317,https://images.gr-assets.com/books/1447303603m/2767052.jpg,https://images.gr-assets.com/books/1447303603s/2767052.jpg");
		String Book2=("11,77203,77203,3295919,283,1594480001,9780000000000,Khaled Hosseini,2003,The Kite Runner ,The Kite Runner,eng,4.26,1813044,1878095,59730,34288,59980,226062,628174,929591,https://images.gr-assets.com/books/1484565687m/77203.jpg,https://images.gr-assets.com/books/1484565687s/77203.jpg");
		String Book3=("40,19501,19501,3352398,185,143038419,9780000000000,Elizabeth Gilbert,2006,Eat%2C pray%2C love: one woman's search for everything across Italy%2C India and Indonesia,Eat%2C Pray%2C Love,eng,3.51,1181647,1206597,49714,100373,149549,310212,332191,314272,https://images.gr-assets.com/books/1503066414m/19501.jpg,https://images.gr-assets.com/books/1503066414s/19501.jpg");
		String Book4= ("58,2956,2956,1835605,2277,142437174,9.78E+12,Mark Twain%2C John Seelye%2C Guy Cardwell,1884,The Adventures of Huckleberry Finn,The Adventures of Huckleberry Finn,eng,3.8,953758,1001491,12448,28467,76630,255722,344356,296316,https://images.gr-assets.com/books/1405973850m/2956.jpg,https://images.gr-assets.com/books/1405973850s/2956.jpg\r\n");

		Book BookTest1= new Book(Book1);
		Book BookTest2=new Book (Book2);
		Book BookTest3=new Book (Book3);
		Book BookTest4= new Book(Book4);

		//Supposed to pass
		if(BookTest1.getId()==1) {
			System.out.println("Pass: The id of the number is "+BookTest1.getId());
		}
		else {
			System.out.println("Fail : The correct id for this Book is "+BookTest1);
		}

		//Supposed to fail
		if (BookTest2.getId() == 40) {
			System.out.println("Pass: The correct id is supposed to be " +BookTest2.getId());

		}
		else {
			System.out.println("Fail : The correct id is "+ BookTest2.getId());
		}

		//Supposed to pass
		if(BookTest1.getName().equals("The Hunger Games (The Hunger Games, #1)")) {
			System.out.println("Pass : The name of the book is \" "+ BookTest1.getName()+"\"" );
		}
		else {
			System.out.println("Fail : The correct name for this book is \" "+ BookTest1.getName()+" \"");
		}

		//Supposed to fail
		if( BookTest3.getIsbn().equals("13") ) {
			System.out.println("Pass: The Correct isbn is "+BookTest3.getIsbn());
		}
		else {
			System.out.println("Fail: The Correct isbn is "+BookTest3.getIsbn());
		}

		//Supposed to pass
		if(BookTest4.getAuthors().length !=3) {
			System.out.println("Fail: The correct length of this author array is 3");
		}
		else {
			System.out.println("Pass : The correct length of this author array is 3. The authors are : ");
			int i=1;
			for (String a : BookTest4.getAuthors()) {
				System.out.println(i+") "+a);
				i++;
			}	
		}
		Book [] Books;
		Rating [] Ratings;
		try {
			Books = GoodReadsFileReader.loadBooks("..\\..\\317-fall2017-sec1-6\\Recommendation\\datafiles\\books\\books.csv");
			Ratings= GoodReadsFileReader.loadRatings("..\\..\\317-fall2017-sec1-6\\Recommendation\\datafiles\\books\\ratings.csv");
		} catch (IOException e) {
			throw new IllegalArgumentException("Invalid entries entered.");
		}

		System.out.println(Books.length);
		System.out.println(Ratings.length);

		for(Rating a : Ratings) {
			System.out.println(a.getUserId());
		}
		
		//String bookRawTest = 
		String s = BookTest1.toRawString();
		System.out.println(s);
		
		Book[] booksToSave = new Book[] {BookTest1,BookTest2,BookTest3,BookTest4};
		try {
			ItemSave.saveToFile(booksToSave,"books2.csv", "bookid,bookname,authors,isbn,imageurl");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}
}
