/**
 * 
 */
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.application.*;
import javafx.collections.*;
import javafx.event.*;
import javafx.stage.*;
/**
 * @author Alex Bellerive
 *
 */


public class Recommender extends  Application   {

	@Override 
	public void start (Stage stage) {
		Group root= new Group();
		Scene scene = new Scene(root,850,500);
		scene.setFill(Color.GAINSBORO);
		stage.setTitle("Recommender Application");
		HBox horizontal= new HBox();
		VBox v= new VBox();
		optionSetup(root,horizontal,v);
		radioBtnSetup(horizontal);
		pathSetup(root);
		
		
		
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
		RadioButton optionM = new RadioButton("Movie");
		RadioButton optionB = new RadioButton("Book");
		horizontal.getChildren().addAll(optionM,optionB);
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
		TextField pathM=new TextField();
		Label pathIndicatorR= new Label("   Enter the path for rating here \t");
		TextField pathR=new TextField();
		Button load = new Button("Load");
		Button save = new Button("Save");
		pathArea.getChildren().addAll(pathIndicatorM,pathM,pathIndicatorR,pathR,load,save);
		root.getChildren().add(pathArea);
	}

}
