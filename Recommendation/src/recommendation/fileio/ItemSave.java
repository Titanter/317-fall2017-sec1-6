/**
 * 
 */
package recommendation.fileio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import recommendation.interfaces.Saveable;

/**
 * @author 1334608
 *
 */
public class ItemSave 
{

	public static <T extends Saveable> void saveToFile(T[] objects, String file, String header) throws IOException
	{
		StringBuilder sb = new StringBuilder();
		sb.append(header + "\n");
		
		for(T t : objects)
		{
			sb.append(t.toRawString() + "\n");
		}
	
		Files.write(Paths.get(file),sb.toString().getBytes());		
	}
}
