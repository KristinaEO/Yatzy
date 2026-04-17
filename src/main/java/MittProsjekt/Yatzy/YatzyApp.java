package MittProsjekt.Yatzy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class YatzyApp extends Application{
    
    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage arg0) throws Exception {
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/MittProsjekt/YatzyRunde.fxml")));
        arg0.setScene(scene);
        arg0.setTitle("Yatzy");
        arg0.show();
    }
}
