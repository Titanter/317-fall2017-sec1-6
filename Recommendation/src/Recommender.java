/**
 * 
 */
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.io.IOException;

import javafx.application.*;
import javafx.collections.*;
import javafx.event.*;
import javafx.stage.*;
import recommendation.fileio.*;
import recommendation.movies.*;
import recommendation.book.*;
/**
 * @author Alex Bellerive
 *
 */
public class Recommender extends  Application  {

	private static RadioButton optionM = new RadioButton("Movie");
	private static RadioButton optionB = new RadioButton("Book");	
	private static TextField pathM = new TextField();
	private static TextField pathR = new TextField();
	private static Movie [] movies;
	private static Rating [] ratings;
	private static Book [] books;
	@Override 
	public void start (Stage stage) {
				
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
		
		//pathM.getText()
		
		pathM.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				
				System.out.println("TThis is just a test this will print in the console " +pathM.getText());
			}
			
		}
		
		
		);
		Label pathIndicatorR= new Label("   Enter the path for rating here \t");
		
		pathR.setOnAction(new EventHandler<ActionEvent>() {
			public void handle(ActionEvent e) {
				System.out.println("This is just a test this will print in the console " +pathR.getText());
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
						movies=MovieLensFileReader.loadMovies(pathM.getText());
						ratings=MovieLensFileReader.loadRatings(pathR.getText());
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}
				}
				else if (optionB.isSelected())
				{
					try {
						books=GoodReadsFileReader.loadBooks(pathM.getText());
						ratings=GoodReadsFileReader.loadRatings(pathR.getText());
						
					} catch (IOException e2) {
						System.out.println("Invalid Path");
					}
				}
				
			}
			
		}
		
		
		);
		Button save = new Button("Save");
		save.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				if(optionM.isSelected())
				{
					
					try {
						ItemSave.saveToFile(movies, pathM.getText(), "movieId,title,genres");
						ItemSave.saveToFile(ratings, pathR.getText(), "userId,movieId,rating");
					} catch (IOException e1) {
						System.out.println("Invalid Path.");
					}
				}
				if(optionB.isSelected())
				{
					
					try {
						ItemSave.saveToFile(books, pathM.getText(), "bookid,bookname,authors,isbn,imageurl");
						ItemSave.saveToFile(ratings, pathR.getText(), "user_id,book_id,rating");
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
		TextField userId= new TextField();
		ComboBox <String> selectionList = new ComboBox <String>();
		//Creating the buttons
		RadioButton ratingOne = new RadioButton("1");
		RadioButton ratingTwo = new RadioButton("2");
		RadioButton ratingThree = new RadioButton("3");
		RadioButton ratingFour = new RadioButton("4");
		RadioButton ratingFive = new RadioButton("5");
		//Setting the button to the same group so they cannot all be selected at once
		ToggleGroup ratings = new ToggleGroup();
		ratingOne.setToggleGroup(ratings);
		ratingTwo.setToggleGroup(ratings);
		ratingThree.setToggleGroup(ratings);
		ratingFour.setToggleGroup(ratings);
		ratingFive.setToggleGroup(ratings);
		
		Button addRating =new Button("Add Rating");

		ratingSection.getChildren().addAll(useridPrompt,userId,selectionList,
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
			
		input.getChildren().addAll(personal,popular,genre,inputGenre,recommendBtn);
		root.getChildren().addAll(titleForRating,input);
	
	}
	
	 
}
