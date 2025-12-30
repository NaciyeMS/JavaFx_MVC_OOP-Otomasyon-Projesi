package navigation;

import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class PageNavigator {
	 private static Stage stage;

	    // Main / Application sınıfında bir kez çağrılır
	    public static void setStage(Stage primaryStage) {
	        stage = primaryStage;
	    }
/*
 * AnchorPane root = (AnchorPane)FXMLLoader.load(getClass().getResource("Login.fxml"));
			Scene scene = new Scene(root,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();*/
	    // Sayfa değiştiren metod
	    public static void navigate(String fxmlPath, int width, int height) {
	        try {
	            Parent root = FXMLLoader.load(
	                    PageNavigator.class.getResource(fxmlPath)
	            );

	            Scene scene = new Scene(root, width, height);
	            stage.setScene(scene);
	            stage.show();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
