/**
 * @Alex Bellerive
 */
package recommendation.book;
import recommendation.interfaces.Item;
 

/**
 * @author 1733565
 *
 */

public class Book implements Item {
	private int id;
	private String name;
	private String isbn;
	private String [] authors;
	
	public Book (String bookInfo){
		String [] info = bookInfo.split(",");
		this.id=Integer.parseInt(info[0]);
		this.isbn=info[5];
		this.name=info[9];
		

		
		
		
		
	}
	
	
	
	public String getName() {
		return this.name;
	}
	
	
	
	
	
	
	
	
	
	

}
