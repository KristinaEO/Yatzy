package MittProsjekt.Yatzy;

import java.io.FileNotFoundException;
import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class YatzySpillFerdigController {

    @FXML
    private ImageView Spiller;

    @FXML
    private ImageView Vinner;

    @FXML
    private ImageView NyttSpill;


    public void initialize() throws FileNotFoundException  {
        String bildePathNyttSpill = "/MittProsjekt/Images/NyttSpill.png";
        NyttSpill.setImage(new Image(getClass().getResourceAsStream(bildePathNyttSpill)));
        setbilder();
    }

    public void setbilder() throws FileNotFoundException {

        SaveWinner save = new SaveWinner();
        int winner = save.loadWinner("Winner");

        if (winner == 1) {
            String bildePath = "/MittProsjekt/Images/Spiller1.png";
            Spiller.setImage(new Image(getClass().getResourceAsStream(bildePath)));
            String bildePathVinner = "/MittProsjekt/Images/Vinner.png";
            Vinner.setImage(new Image(getClass().getResourceAsStream(bildePathVinner)));
        } 
        else if (winner == 2) {
            String bildePath = "/MittProsjekt/Images/Spiller2.png";
            Spiller.setImage(new Image(getClass().getResourceAsStream(bildePath)));
            String bildePathVinner = "/MittProsjekt/Images/Vinner.png";
            Vinner.setImage(new Image(getClass().getResourceAsStream(bildePathVinner)));
        } 
        else {
            String bildePathVinner = "/MittProsjekt/Images/Uavgjort.png";
            Vinner.setImage(new Image(getClass().getResourceAsStream(bildePathVinner)));
        }
    }

    public void NyttSpillKlikk(MouseEvent event) {
        SaveMyYatzyGame save = new SaveMyYatzyGame();
        try {
            save.SkrivOverFil("Saves");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/MittProsjekt/YatzyRunde.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
