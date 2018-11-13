/**
 * 
 */
package recommendation.interfaces;
import recommendation.movies.Rating;
import java.util.ArrayList;
/**
 * @author 1334608
 *
 */
public class PopularRecommender<T extends Item> implements IRecommender <T> 
{
	private ArrayList<T> type ;
	private Rating [] ratings ;
	
		public PopularRecommender(Rating [] rate, ArrayList<T> type) {

			Rating []  newRate = new Rating [rate.length];
			for (int i=0;i<rate.length;i++) {
				newRate[i] = rate[i]; 
			}
			
			for (int i =0; i<rate.length; i++) {
				Rating rating ;
				for (int j=i+1;j<newRate.length;j++) {
					if (newRate[i].getRating() > newRate[j].getRating()) {
						rating = newRate[i];
						newRate[i] = newRate [j];
						newRate[j] = rating;
					} 
				}
				this.ratings=newRate;
			}


			ArrayList<T> newType = new ArrayList<T>();
			
			for (int i=0;i<type.size();i++) {
				newType.set(i, type.get(i));
			}

			for (int i =0; i<newType.size(); i++) {
				int typeID = newType.get(i).getId();
				for (int j=i+1;j < newType.size();j++ ) {
					int typeID2 = newType.get(j).getId();
					if (typeID > typeID2) {
						T temp = newType.get(i);
						newType.set(i, newType.get(j));
						newType.set(j, temp);
					}
				}
			}
			this.type = newType;
		}
		
		
		public ArrayList<T> testReturnSorted() {
			return this.type;
		}
		
		public Rating [] testReturnSortedTwoPointOh() {
			return this.ratings;
		}

	public ArrayList<T> recommend(int userId, int n) 
	{
		int ratedCount = 0;
		int ratedCounter = 0;
		int unratedCount = 0;
		ArrayList<T> type = this.type;
		Rating [] ratings = this.ratings;
		
		for(int i = 0; i < ratings.length; i++) {
			int ratingId = ratings[i].getUserId();
			if(userId == ratingId) {
				ratedCount++;
			}
		}
		
		Rating[] ratedType = new Rating[ratedCount];
		
		for(int i = 0; i < ratings.length; i++) {
			int ratingId = ratings[i].getUserId();
			if(userId == ratingId) {
				ratedType[ratedCounter] = ratings[i];
				ratedCounter++;
			}
		}
		for(int i = 0; i < type.size(); i++) {
			int typeId = type.get(i).getId();
			boolean notRated = true;
			for(int j = 0; j < ratedType.length; j++) {
				int ratedMovieId = ratedType[j].getMovieId();
				if(typeId == ratedMovieId) {
					notRated = false;
				}
			}
			if(notRated == true) {
				unratedCount++;
			}
		}
		
		ArrayList<T> returnedArray = new ArrayList<T>();
		
		if(unratedCount >= n) {
			ArrayList<T> TopArray = new ArrayList<T>();
			int count = 0; 
			while (count < n) {
				for(int i = 0; i < type.size(); i++) {
					int typeId = type.get(i).getId();
					boolean notRated = true;
					for(int j = 0; j < ratedType.length; j++) {
						int ratedTypeId = ratedType[j].getMovieId();
						if(typeId == ratedTypeId) {
							notRated = false;
						}
					}
					if(notRated == true) {
						TopArray.set(count, type.get(i));
						count++;
					}
					if(count == n) {
						break;
					}
				}
			}
			returnedArray = TopArray;
		}else if(unratedCount < n) {
			ArrayList<T> TopArray = new ArrayList<T>();
			int count = 0; 
			while (count < unratedCount) {
				for(int i = 0; i < type.size(); i++) {
					int typeId = type.get(i).getId();
					boolean notRated = true;
					for(int j = 0; j < ratedType.length; j++) {
						int ratedMovieId = ratedType[j].getMovieId();
						if(typeId == ratedMovieId) {
							notRated = false;
						}
					}
					if(notRated == true) {
						TopArray.set(count, type.get(i));
						count++;
					}
					if(count == unratedCount) {
						break;
					}
				}
			}
			returnedArray = TopArray;
		}
		return returnedArray;
	}	
			
}
