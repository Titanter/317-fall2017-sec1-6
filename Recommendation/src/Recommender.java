/**
 * 
 */
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import java.io.IOException;
import java.util.ArrayList;

import javafx.application.*;
import javafx.collections.*;
import javafx.event.*;
import javafx.stage.*;
import recommendation.fileio.*;
import recommendation.interfaces.PersonalizedRecommender;
import recommendation.interfaces.PopularRecommender;
import recommendation.movies.*;
import recommendation.book.*;

/**
 * @author Alex Bellerive, Tian-Su Zhong
 *
 */
public class Recommender extends  Application  {

	private static RadioButton optionM = new RadioButton("Movie");
	private static RadioButton optionB = new RadioButton("Book");	
	private static TextField pathM = new TextField();
	private static TextField pathR = new TextField();
	private static Movie [] movies;
	private static Book [] books;
	private static Rating [] ratings;
	private static Movie [] savedMovies;
	private static Book [] savedBooks;
	private static Rating [] savedRatings;
	private static ComboBox<String> selectionList = new ComboBox<String>();
	private static TextField userIdText = new TextField();
	private static int userId;
	private static int selectedMovieId;
	private static int selectedBookId;

	@Override 
	public void start (Stage stage) {
		selectionList.setMaxWidth(150);		
		Group root= new Group();
		Scene scene = new Scene(root,850,550);
		scene.setFill(Color.GAINSBORO);
		stage.setTitle("Recommender Application");
		HBox horizontal= new HBox();
		VBox v= new VBox();

		optionSetup(root,horizontal,v);
		radioBtnSetup(horizontal);
		pathSetup(root);
		ratingSetup(root);
		typeOfRatingSetup(root);
		stage.setScene(scene);
		stage.show();
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {		
		Application.launch(args);
	}

	public static void radioBtnSetup(HBox horizontal) {
		// Creating Buttons

		// Adding it to the HBox
		horizontal.getChildren().addAll(optionM,optionB);
		//Adding it to the same group
		ToggleGroup MovieBook = new ToggleGroup();
		optionM.setToggleGroup(MovieBook);
		optionB.setToggleGroup(MovieBook);
	}

	public static void optionSetup(Group root,HBox horizontal,VBox v) {
		Label title= new Label("Choose what type of rating you want? \t");
		horizontal.getChildren().add(title);
		v.getChildren().add(horizontal);
		root.getChildren().addAll(horizontal,v);
	}

	public static void pathSetup(Group root){
		HBox pathArea= new HBox();
		pathArea.setLayoutY(25);
		Label pathIndicatorM= new Label("Enter the path for movies or books here \t");


		pathM.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e)  {
				try {
					if(optionM.isSelected()) {
						movies =MovieLensFileReader.loadMovies(pathM.getText());
						System.out.println(pathM.getText());
					}else if (optionB.isSelected()) {
						books =GoodReadsFileReader.loadBooks(pathM.getText());
						System.out.println(pathM.getText());
					}
				} 
				catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			}

		}


				);
		Label pathIndicatorR= new Label("   Enter the path for rating here \t");

		pathR.setOnAction(new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				try {
					if(optionM.isSelected()) {
						ratings =MovieLensFileReader.loadRatings(pathR.getText());
						System.out.println(pathR.getText());
					}else if (optionB.isSelected()) {
						ratings =GoodReadsFileReader.loadRatings(pathR.getText());
						System.out.println(pathR.getText());
					}
				} 
				catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}

		}
				);
		Button load = new Button("Load");
		load.setOnAction(new EventHandler<ActionEvent>() {
			@Override

			public void handle(ActionEvent e) {

				if(optionM.isSelected())
				{				
					try {
						savedMovies=MovieLensFileReader.loadMovies(pathM.getText());
						savedRatings=MovieLensFileReader.loadRatings(pathR.getText());						
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}

					ObservableList<String> names = FXCollections.observableArrayList();
					names.clear();
					for (Movie m : savedMovies) {

						names.add(m.getName());
					}


					selectionList.getItems().addAll(names);
					System.out.println(selectionList);

					//selectionList.getValue();
				}
				else if (optionB.isSelected())
				{
					try {
						savedBooks=GoodReadsFileReader.loadBooks(pathM.getText());
						savedRatings=GoodReadsFileReader.loadRatings(pathR.getText());

					} catch (IOException e2) {
						System.out.println("Invalid Path");
					}

					ObservableList<String> names = FXCollections.observableArrayList();

					for (Book b : savedBooks) {

						names.add(b.getName());
					}


					selectionList.getItems().addAll(names);
					System.out.println(selectionList);
				}				
			}	
		}

		//D:\recommendapp\317-fall2017-sec1-6\Recommendation\datafiles\sorted\movies.csv
		//D:\recommendapp\317-fall2017-sec1-6\Recommendation\datafiles\books\books.csv
		//..\\..\\317-fall2017-sec1-6\\Recommendation\\datafiles\\books\\books.csv
				);
		Button save = new Button("Save");
		save.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				if(optionM.isSelected())
				{

					try {
						ItemSave.saveToFile(savedMovies, pathM.getText(), "movieId,title,genres");
						ItemSave.saveToFile(savedRatings, pathR.getText(), "userId,movieId,rating");
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}
				}
				if(optionB.isSelected())
				{

					try {
						ItemSave.saveToFile(savedBooks, pathM.getText(), "bookid,bookname,authors,isbn,imageurl");
						ItemSave.saveToFile(savedRatings, pathR.getText(), "user_id,book_id,rating");
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}
				}

			}

		}
				);
		pathArea.getChildren().addAll(pathIndicatorM,pathM,pathIndicatorR,pathR,load,save);
		root.getChildren().add(pathArea);
	}

	public static void ratingSetup(Group root){
		//Creating new HBox exclusively for the rating title with the Y at 50 so its spaced out evenly
		HBox ratingTitle=new HBox();
		Label title = new Label ("Enter your rating below");
		ratingTitle.setLayoutY(50);
		ratingTitle.getChildren().add(title);
		//HBox for the part below containing the lable,textfield,and radiobuttons
		HBox ratingSection=new HBox();
		Label useridPrompt = new Label ("Enter your user id \t");
		ratingSection.setLayoutY(75);



		//Creating the buttons
		RadioButton ratingOne = new RadioButton("1");
		RadioButton ratingTwo = new RadioButton("2");
		RadioButton ratingThree = new RadioButton("3");
		RadioButton ratingFour = new RadioButton("4");
		RadioButton ratingFive = new RadioButton("5");
		//Setting the button to the same group so they cannot all be selected at once
		ToggleGroup ratingsGroup = new ToggleGroup();
		ratingOne.setToggleGroup(ratingsGroup);
		ratingTwo.setToggleGroup(ratingsGroup);
		ratingThree.setToggleGroup(ratingsGroup);
		ratingFour.setToggleGroup(ratingsGroup);
		ratingFive.setToggleGroup(ratingsGroup);
		
		userIdText.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				userId = Integer.parseInt(userIdText.getText());
			}
			
		});

		Button addRating =new Button("Add Rating");
	
		addRating.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				if(optionM.isSelected())
				{
						selectedMovieId=-1;
					try {
						ratings=java.util.Arrays.copyOf( ratings, ratings.length+1);
						for (int i=0; i<movies.length;i++)
						{
							if(selectionList.getValue() == movies[i].getName())
							{
								selectedMovieId = movies[i].getId();
							}
						}

						ratings[ratings.length-1] = new recommendation.movies.Rating(userIdText.getText()+","+selectedMovieId+ ","+
								((RadioButton)ratingsGroup.getSelectedToggle()).getText());
						ItemSave.saveToFile(ratings, pathR.getText(), "userId,movieId,rating");
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}
				}
				if(optionB.isSelected())
				{
					selectedBookId=-1;
					try {
						ratings=java.util.Arrays.copyOf( ratings, ratings.length+1);
						for (int i=0; i<books.length;i++)
						{
							if(selectionList.getValue() == books[i].getName())
							{
								selectedBookId = books[i].getId();
							}
						}
						
						ratings[ratings.length-1] = new recommendation.movies.Rating(userIdText.getText()+","+selectedBookId+","
						+((RadioButton)ratingsGroup.getSelectedToggle()).getText());
						
						ItemSave.saveToFile(ratings, pathR.getText(), "userid,bookid,rating");
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}
				}

			}

		}
				);




		ratingSection.getChildren().addAll(useridPrompt,userIdText,selectionList,
				ratingOne,ratingTwo,ratingThree,ratingFour,ratingFive,addRating);
		root.getChildren().addAll(ratingTitle,ratingSection);
	}
	public static void typeOfRatingSetup(Group root){
		HBox titleForRating= new HBox();
		titleForRating.setLayoutY(100);
		Label title = new Label("Choose what type of Rating you want");
		titleForRating.getChildren().add(title);

		HBox input=new HBox();
		input.setLayoutY(125);

		//Creating button
		RadioButton personal = new RadioButton("Personal");
		RadioButton popular = new RadioButton("Popular");
		//Setting the button to the same group so they cannot all be selected at once
		ToggleGroup typeOfRating= new ToggleGroup();
		personal.setToggleGroup(typeOfRating);
		popular.setToggleGroup(typeOfRating);
		Label genre =new Label("\t Genre  \t");
		TextField inputGenre= new TextField();
		inputGenre.setLayoutX(50);
		Button recommendBtn = new Button("Recommend!");

		Label resultBox =new Label("Your Recommendation will be displayed here");
		resultBox.setLayoutY(150);
		resultBox.setMinHeight(350);
		resultBox.setMinWidth(850);

		recommendBtn.setOnAction(new EventHandler<ActionEvent>() {
			@Override

			public void handle(ActionEvent e) {		

				String message = "";
				
				if(optionM.isSelected()) {
					if(personal.isSelected()) {
						
						PersonalizedRecommender<Movie> perso = new PersonalizedRecommender<Movie>(movies, ratings);
						ArrayList<Movie> array = perso.recommend(userId, 10);
						
						for (Movie movie : array) {
							String temp = movie.toString();
							message += temp + "\n";
						}
						
					}else if (popular.isSelected()) {
						PopularRecommender<Movie> popu = new PopularRecommender<Movie>(ratings, movies);
						ArrayList<Movie> array = popu.recommend(userId, 10);
						
						for (Movie movie : array) {
							String temp = movie.toString();
							message += temp + "\n";
						}
					}
					
				} else if(optionB.isSelected()) {
					
					if(personal.isSelected()) {
						
						PersonalizedRecommender<Book> perso = new PersonalizedRecommender<Book>(books, ratings);
						ArrayList<Book> array = perso.recommend(userId, 10);
						
						for (Book book : array) {
							String temp = book.toString();
							message += temp + "\n";
						}
						
					}else if (popular.isSelected()) {
						PopularRecommender<Book> popu = new PopularRecommender<Book>(ratings, books);
						ArrayList<Book> array = popu.recommend(userId, 10);
						
						for (Book book : array) {
							String temp = book.toString();
							message += temp + "\n";
						}
					}
				}
				
				Alert alert = new Alert(AlertType.INFORMATION);
				alert.setTitle("Results");
				alert.setHeaderText(null);
				alert.setContentText(message);

				alert.showAndWait();

			}
		}
				);


		input.getChildren().addAll(personal,popular,genre,inputGenre,recommendBtn);
		root.getChildren().addAll(titleForRating,input,resultBox);

	}


}
