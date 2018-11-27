
package recommendation.book;
import recommendation.interfaces.Item;
import recommendation.interfaces.Saveable;



/**
 * @author Alex Bellerive
 *
 */

public class Book implements Item, Saveable {
	/**
	 * @param id the id of the specific book given
	 * @param name the title of the book 
	 * @param authors the author or authors of the book given
	 * @param isbn the isbn of the given book
	 */

	private int id;
	private String name;
	private String [] authors;
	private String isbn;
	private String imageUrl;

	/**
	 * This constructor takes a line from the given book file and assigns
	 * the important info into arrays and the feilds
	 * @param bookInfo
	 */
	public Book (String bookInfo){

		String [] info = bookInfo.split(",");

		if (info.length == 23)
		{
			this.id=Integer.parseInt(info[0]);
			info[10]= info[10].replace("%2C", ",");
			this.name=info[10];
			if(info[7].contains("%2C"))
			{
				info [7] =info[7].replace("%2C ", ",");
				this.authors=info[7].split(",");
			}
			else
			{
				this.authors=info[7].split("/n");
			}

			this.isbn=info[5];
			this.imageUrl=info[22];
		}
		else if (info.length == 5)
		{
			this.id=Integer.parseInt(info[0]);
			info[1]= info[1].replace("%2C", ",");
			this.name=info[1];
			if(info[2].contains("%2C"))
			{
				info [2] =info[2].replace("%2C ", ",");
				this.authors=info[2].split(",");
			}
			else
			{
				this.authors=info[2].split("/n");
			}
			this.isbn=info[3];
			this.imageUrl=info[4];
		}
		else 
		{
			throw new IllegalArgumentException("Not a valid book formating.");
		}
		/**
		 * Add if array size is 4 then set attributes
		 * due to ItemSave Class
		 * also change first if != 4 then also throw exception
		 */
	}


	/**
	 * Implemented from Item
	 * @return a string representing the String 
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * 
	 * @return an int representing the id
	 */
	public int getId() {
		return this.id;
	}

	/**
	 * 
	 * @return returns the array that contains the author(s) that created this book
	 */
	public String [] getAuthors() {
		String [] copyAuthor= new String [this.authors.length];
		for (int i=0;i<this.authors.length;i++) {
			copyAuthor[i]=this.authors[i];
		}
		return copyAuthor;
	}

	/**
	 * 
	 * @return String of the isbn
	 */
	public String getIsbn() {
		return this.isbn;
	}
	public String getImageUrl() {
		return this.imageUrl;
	}
	/**
	 * @return data to save
	 */
	/**
	 * 
	private int id;
	private String name;
	private String [] authors;
	private String isbn;
	 */
	public String toRawString() {
		StringBuilder s = new StringBuilder (((Integer)(this.id)).toString());
		s.append(",");
		s.append(this.name);
		s.append(",");
		for( String s2  : this.authors) {
			s.append(s2+",");
		}
		s.append(this.isbn);
		return s.toString();
	}

}
