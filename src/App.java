
import java.util.Objects;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    public static void main(String[] args) throws Exception {
        
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            //FXMLLoader(getClass().getResource("view1.fxml"));
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getClassLoader().getResource("view.fxml")));
            Parent root = loader.load();
            // Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getClassLoader().getResource("view1.fxml")));

            // Create the scene with the loaded FXML layout
            Scene scene = new Scene(root);
            primaryStage.setTitle("Calculator");
            primaryStage.setResizable(false);
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (Exception e) {
            System.out.println(e);
            // throw new FileNotFoundException("Error: FXML File not found");
        }
    }
}
