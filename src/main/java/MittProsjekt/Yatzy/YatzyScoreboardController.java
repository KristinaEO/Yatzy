package MittProsjekt.Yatzy;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class YatzyScoreboardController {
    
    @FXML
    private Button Tilbake;

    @FXML
    private ImageView Yatzy;

    @FXML
    public void initialize() throws FileNotFoundException {

        String bildePath = "/MittProsjekt/Images/Yatzy.png";
        Yatzy.setImage(new Image(getClass().getResourceAsStream(bildePath)));

        String bildePathTilbake = "/MittProsjekt/Images/Tilbake.png";
        ((ImageView) Tilbake.getGraphic()).setImage(new Image(getClass().getResourceAsStream(bildePathTilbake)));

        setScore();
    }

    @FXML
    public void TilbakeKlikk(ActionEvent event2) {
        System.out.println("TilbakeKlikk: clicked");
        try {
            Parent root2 = FXMLLoader.load(getClass().getResource("/MittProsjekt/YatzyRunde.fxml"));
            Stage stage2 = (Stage) ((Node) event2.getSource()).getScene().getWindow();
            Scene scene2 = new Scene(root2);
            stage2.setScene(scene2);
            stage2.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private ImageView S11Enere;
    @FXML
    private ImageView S11Toere;
    @FXML
    private ImageView S11Treere;
    @FXML
    private ImageView S11Firere;
    @FXML
    private ImageView S11Femmere;
    @FXML
    private ImageView S11Seksere;
    @FXML
    private ImageView S11SumFørBonus;
    @FXML
    private ImageView S12SumFørBonus;
    @FXML
    private ImageView S13SumFørBonus;
    @FXML
    private ImageView S11Bonus;
    @FXML
    private ImageView S11EtPar;
    @FXML
    private ImageView S11ToPar;
    @FXML
    private ImageView S11TreLike;
    @FXML
    private ImageView S11FireLike;
    @FXML
    private ImageView S11LitenStraight;
    @FXML
    private ImageView S11StorStraight;
    @FXML
    private ImageView S11Hus;
    @FXML
    private ImageView S11Sjanse;
    @FXML
    private ImageView S11Yatzy;
    @FXML
    private ImageView S11SumTot;
    @FXML
    private ImageView S12SumTot;
    @FXML
    private ImageView S13SumTot;
    
    @FXML
    private ImageView S21Enere;
    @FXML
    private ImageView S21Toere;
    @FXML
    private ImageView S21Treere;
    @FXML
    private ImageView S21Firere;
    @FXML
    private ImageView S21Femmere;
    @FXML
    private ImageView S21Seksere;
    @FXML
    private ImageView S21SumFørBonus;
    @FXML
    private ImageView S22SumFørBonus;
    @FXML
    private ImageView S23SumFørBonus;
    @FXML
    private ImageView S21Bonus;
    @FXML
    private ImageView S21EtPar;
    @FXML
    private ImageView S21ToPar;
    @FXML
    private ImageView S21TreLike;
    @FXML
    private ImageView S21FireLike;
    @FXML
    private ImageView S21LitenStraight;
    @FXML
    private ImageView S21StorStraight;
    @FXML
    private ImageView S21Hus;
    @FXML
    private ImageView S21Sjanse;
    @FXML
    private ImageView S21Yatzy;
    @FXML
    private ImageView S21SumTot;
    @FXML
    private ImageView S22SumTot;
    @FXML
    private ImageView S23SumTot;

    Utregninger utregninger = new Utregninger();

    public void setScore() throws FileNotFoundException {
        SaveMyYatzyGame save = new SaveMyYatzyGame();
        YatzyGame game = save.load("Saves");
            Spiller spiller1 = game.getSpiller1();
            Spiller spiller2 = game.getSpiller2();
            if (spiller1.getBonus()) {
                S11Bonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/50.png")));
            }
            else {
                S11Bonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/0.png")));
            }
            if (spiller2.getBonus()) {
                S21Bonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/50.png")));
            }
            else {
                S21Bonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/0.png")));
            }
            setScoreFørBonus(spiller1, spiller2);
            setScoreTot(spiller1, spiller2);
            S11Enere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(0) + ".png")));
            S11Toere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(1) + ".png")));
            S11Treere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(2) + ".png")));
            S11Firere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(3) + ".png")));
            S11Femmere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(4) + ".png")));
            S11Seksere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(5) + ".png")));
            S11EtPar.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(6) + ".png")));
            S11ToPar.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(7) + ".png")));
            S11TreLike.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(8) + ".png")));
            S11FireLike.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(9) + ".png")));
            S11LitenStraight.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(10) + ".png")));
            S11StorStraight.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(11) + ".png")));
            S11Hus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(12) + ".png")));
            S11Sjanse.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(13) + ".png")));
            S11Yatzy.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller1.getPoengIndex(14) + ".png")));

            S21Enere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(0) + ".png")));
            S21Toere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(1) + ".png")));
            S21Treere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(2) + ".png")));
            S21Firere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(3) + ".png")));
            S21Femmere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(4) + ".png")));
            S21Seksere.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(5) + ".png")));
            S21EtPar.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(6) + ".png")));
            S21ToPar.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(7) + ".png")));
            S21TreLike.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(8) + ".png")));
            S21FireLike.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(9) + ".png")));
            S21LitenStraight.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(10) + ".png")));
            S21StorStraight.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(11) + ".png")));
            S21Hus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(12) + ".png")));
            S21Sjanse.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(13)+ ".png")));
            S21Yatzy.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + spiller2.getPoengIndex(14) + ".png")));
        }

    public void setScoreFørBonus(Spiller spiller1, Spiller spiller2) {
        int sumspiller1 = spiller1.getPoengFørBonus();

        List<Integer> sifre1 = String.valueOf(sumspiller1) 
            .chars()                               
            .mapToObj(c -> Character.getNumericValue(c)) 
            .collect(Collectors.toList()); 

        int sumspiller2 = spiller2.getPoengFørBonus();

        List<Integer> sifre2 = String.valueOf(sumspiller2) 
            .chars()                               
            .mapToObj(c -> Character.getNumericValue(c)) 
            .collect(Collectors.toList()); 

        
        if (sifre1.size() == 1) {
            S11SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sumspiller1 + ".png")));
        }
        else if (sifre1.size() == 2) {
            S11SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(0) + ".png")));
            S12SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(1) + ".png")));
        }
        else if (sifre1.size() == 3) {
            S11SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(0) + ".png")));
            S12SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(1) + ".png")));
            S13SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(2) + ".png")));
        }

        if (sifre2.size() == 1) {
            S21SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sumspiller2 + ".png")));
        }
        else if (sifre2.size() == 2) {
            S21SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(0) + ".png")));
            S22SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(1) + ".png")));
        }
        else if (sifre2.size() == 3) {
            S21SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(0) + ".png")));
            S22SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(1) + ".png")));
            S23SumFørBonus.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(2) + ".png")));
        }
    }

    public void setScoreTot(Spiller spiller1, Spiller spiller2) {
        
        int sumtotspiller1 = spiller1.getTotalPoeng();

        List<Integer> sifre1 = String.valueOf(sumtotspiller1) 
            .chars()                               
            .mapToObj(c -> Character.getNumericValue(c)) 
            .collect(Collectors.toList()); 

        int sumtotspiller2 = spiller2.getTotalPoeng();

        List<Integer> sifre2 = String.valueOf(sumtotspiller2) 
            .chars()                               
            .mapToObj(c -> Character.getNumericValue(c)) 
            .collect(Collectors.toList()); 

        
        if (sifre1.size() == 1) {
            S11SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sumtotspiller1 + ".png")));
        }

        else if (sifre1.size() == 2) {
            S11SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(0) + ".png")));                
            S12SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(1) + ".png")));
        }
        else if (sifre1.size() == 3) {
            S11SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(0) + ".png")));
            S12SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(1) + ".png")));
            S13SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre1.get(2) + ".png")));
        }

        if (sifre2.size() == 1) {
            S21SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sumtotspiller2 + ".png")));
        }
        else if (sifre2.size() == 2) {
            S21SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(0) + ".png")));
            S22SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(1) + ".png")));
        }
        else if (sifre2.size() == 3) {
            S21SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(0) + ".png")));
            S22SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(1) + ".png")));
            S23SumTot.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + sifre2.get(2) + ".png")));
        }
    }

}