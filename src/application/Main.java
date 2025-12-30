package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import navigation.PageNavigator;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;


public class Main extends Application {
    @Override
	public void start(Stage primaryStage) {
		/*try {
			AnchorPane root = (AnchorPane)FXMLLoader.load(getClass().getResource("Login.fxml"));
			Scene scene = new Scene(root,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}*/
    	  PageNavigator.setStage(primaryStage);

          PageNavigator.navigate( "/application/AdminPanel.fxml",   666,  400  );
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
