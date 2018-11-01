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
	/**
	 * 
	 * 
	 */
	private int id;
	private String name;
	private String [] authors;
	private String isbn;
	
	public Book (String bookInfo){
		
		String [] info = bookInfo.split(",");
		if(info.length != 23) {
			throw new IllegalArgumentException("Not a valid book formating.");
		}
		this.id=Integer.parseInt(info[0]);
		info[10]= info[10].replace("%2C", ",");
		this.name=info[10];
		
		this.isbn=info[5];
	}
	
	public int getId() {
		return this.id;
	}
	
	public String getName() {
		return this.name;
	}
	
	public String [] getAuthors() {
		String [] copyAuthor= new String [this.authors.length];
		for (int i=0;i<this.authors.length;i++) {
			copyAuthor[i]=this.authors[i];
		}
		return copyAuthor;
	}
	
	public String getIsbn() {
		return this.isbn;
	}
	
	
	
	
	
	
	

}
