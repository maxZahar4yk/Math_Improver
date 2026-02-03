package math.imprvr.math_improver;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    public static Pane p=new Pane();
    public static Scene scene=new Scene(p,900,900);
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("mainWindow.fxml"));
        scene = new Scene(fxmlLoader.load(), 1200, 800);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
    public static void openNewWindow() throws IOException {
        Stage currentStage = (Stage) scene.getWindow();
        currentStage.close();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene newScene = new Scene(fxmlLoader.load(), 1200, 800);

        Stage newStage = new Stage();
        newStage.setScene(newScene);
        newStage.setResizable(false);

        newStage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}