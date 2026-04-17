package MittProsjekt.Yatzy;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.FileNotFoundException;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class YatzyRundeController {

    @FXML
    private ImageView terning1;

    @FXML
    private ImageView terning2;

    @FXML
    private ImageView terning3;

    @FXML
    private ImageView terning4;

    @FXML
    private ImageView terning5;

    @FXML
    private ImageView trillterning;

    @FXML
    private ImageView backgroundImage;

    @FXML
    private ImageView scoreboard;

    @FXML
    private Button Blokk;

    @FXML
    private ImageView Spiller;

    private YatzyGame game = new YatzyGame();
    private Utregninger utregninger = new Utregninger();

    @FXML
    public void initialize() throws FileNotFoundException {
        SaveMyYatzyGame save = new SaveMyYatzyGame();
        YatzyGame loadedGame = save.load("Saves");
        if (loadedGame != null) {
            this.game = loadedGame;
        }
        oppdaterTerningBilder();
        String bildePath = "/MittProsjekt/Images/TrillTerningBlå.png";
        trillterning.setImage(new Image(getClass().getResourceAsStream(bildePath)));
        String bildePathBlokk = "/MittProsjekt/Images/Blokk.png";
        ((ImageView) Blokk.getGraphic()).setImage(new Image(getClass().getResourceAsStream(bildePathBlokk)));
        String bildePathRunde = "/MittProsjekt/Images/" + game.getKategori() + ".png";
        scoreboard.setImage(new Image(getClass().getResourceAsStream(bildePathRunde)));
        String bildePathS1 = "/MittProsjekt/Images/Spiller1.png";
        Spiller.setImage(new Image(getClass().getResourceAsStream(bildePathS1)));
    }

    public void byttSpiller() {
        if (game.getAktivSpillerNum() == 1) {
            String bildePathS2 = "/MittProsjekt/Images/Spiller2.png";
            Spiller.setImage(new Image(getClass().getResourceAsStream(bildePathS2)));
            game.byttSpiller();
        } 
        else {
            String bildePathS1 = "/MittProsjekt/Images/Spiller1.png";
            Spiller.setImage(new Image(getClass().getResourceAsStream(bildePathS1)));
            game.byttSpiller();
        }
    }

    public void setScore(Spiller spiller) {
        for (String k : game.getKategorier()) {
            spiller.setPoengFørBonus(utregninger.sumFørBonus(spiller));
            spiller.setTotalPoeng(utregninger.sumTot(spiller));
            if (k.equals(game.getKategori())) {
                if (k == "Enere") {
                    int i = utregninger.sumTall(1, game.getTerninger());
                    spiller.setPoeng(0, i);
                }
                else if (k == "Toere") {
                    int i = utregninger.sumTall(2, game.getTerninger());
                    spiller.setPoeng(1, i);
                }
                else if (k == "Treere") {
                    int i = utregninger.sumTall(3, game.getTerninger());
                    spiller.setPoeng(2, i);                                                           
                }
                else if (k == "Firere") {
                    int i = utregninger.sumTall(4, game.getTerninger());
                    spiller.setPoeng(3, i);
                }
                else if (k == "Femere") {
                    int i = utregninger.sumTall(5, game.getTerninger());
                    spiller.setPoeng(4, i);   
                }
                else if (k == "Seksere") {
                    int i = utregninger.sumTall(6, game.getTerninger());
                    spiller.setPoeng(5, i);
                    boolean bonus = game.getBonus();
                    spiller.setBonus(bonus);
                }
                else if (k == "Par") {
                    int i = utregninger.sumEtpar(game.getTerninger());
                    spiller.setPoeng(6, i);
                }
                else if (k == "Topar") {
                    int i = utregninger.sumToPar(game.getTerninger());
                    spiller.setPoeng(7, i);
                }
                else if (k == "TreLike") {
                    int i = utregninger.sumlike(game.getTerninger(), 3);
                    spiller.setPoeng(8, i);
                }
                else if (k == "FireLike") {
                    int i = utregninger.sumlike(game.getTerninger(), 4);
                    spiller.setPoeng(9, i);
                }
                else if (k == "LitenStraight") {
                    int i = utregninger.sumLitenStraight(game.getTerninger());
                    spiller.setPoeng(10, i);
                }
                else if (k == "StorStraight") {
                    int i = utregninger.sumStorStraight(game.getTerninger());
                    spiller.setPoeng(11, i);
                }
                else if (k == "Hus") {
                    int i = utregninger.sumHus(game.getTerninger());
                    spiller.setPoeng(12, i);
                }
                else if (k == "Sjanse") {
                    int i = utregninger.sumSjanse(game.getTerninger());
                    spiller.setPoeng(13, i);
                }
                else if (k == "Yatzy") {
                    if (utregninger.sumlike(game.getTerninger(), 5) > 0) {
                        spiller.setPoeng(14, 50);
                    }    
                }
                else {
                    return;
                }
            }
            else {
                continue;
            }
        }
    }

    @FXML
    public void BlokkKlikk(ActionEvent event1) throws FileNotFoundException {
        System.out.println("BlokkKlikk: clicked");
        SaveMyYatzyGame save = new SaveMyYatzyGame();
        save.save("Saves", game);
        try {
            Parent root1 = FXMLLoader.load(getClass().getResource("/MittProsjekt/Scoreboard.fxml"));
            Stage stage1 = (Stage) ((Node) event1.getSource()).getScene().getWindow();
            Scene scene1 = new Scene(root1);
            stage1.setScene(scene1);
            stage1.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void terningKlikk1() {
        game.terningKlikk(game.getTerning(0));
        oppdaterTerningBilder();
    }

    @FXML
    public void terningKlikk2() {
        game.terningKlikk(game.getTerning(1));
        oppdaterTerningBilder();
    }

    @FXML
    public void terningKlikk3() {
        game.terningKlikk(game.getTerning(2));
        oppdaterTerningBilder();
    }

    @FXML
    public void terningKlikk4() {
        game.terningKlikk(game.getTerning(3));
        oppdaterTerningBilder();
    }

    @FXML
    public void terningKlikk5() {
        game.terningKlikk(game.getTerning(4));
        oppdaterTerningBilder();
    }

    @FXML
    public void TrillTerningKlikk(MouseEvent event3) {
        if (game.getAntallGjenståendeKast() <= 0) {
            setScore(game.getAktivSpiller());
            System.out.println(game.getRunde());
            System.out.println(game.getAktivSpillerNum());
            if (game.getRunde() >= 15 && game.getAktivSpillerNum() == 2) {
                game.setSpillOver(true);
                try {
                    SaveWinner saveWinner = new SaveWinner();
                    saveWinner.save("Winner", game);
                    Parent root3 = FXMLLoader.load(getClass().getResource("/MittProsjekt/SpillFerdig.fxml"));
                    Stage stage3 = (Stage) trillterning.getScene().getWindow();

                    stage3.setScene(new Scene(root3));
                    stage3.show();
                } catch (IOException e) {
                    System.out.println(getClass().getResource("/MittProsjekt/SpillFerdig.fxml"));
                    System.out.println("Feil ved innlastning av SpillFerdig.fxml");
                    e.printStackTrace();
                }
                return;
            }
            if (game.getAktivSpillerNum() == 1) {
                byttSpiller();
            }
            else {
                byttSpiller();
                game.setRundeEnOpp();
            }
            scoreboard.setImage(new Image(getClass().getResourceAsStream("/MittProsjekt/Images/" + game.getKategori() + ".png")));
            game.setAntallGjenståendeKast(3);
            game.låsOppAlleTerninger();
            game.runde();
            oppdaterTerningBilder();
            return;
            }
        game.runde();
        oppdaterTerningBilder();
    }

    private void oppdaterTerningBilder() {
        if (game.getTerning(0).sjekkOmLåst()) {
            setTerningBildeLåst(terning1, game.getTerning(0).getVerdi());
        } else {
            setTerningBildeIkkeLåst(terning1, game.getTerning(0).getVerdi());
        }
        if (game.getTerning(1).sjekkOmLåst()) {
            setTerningBildeLåst(terning2, game.getTerning(1).getVerdi());
        } else {
            setTerningBildeIkkeLåst(terning2, game.getTerning(1).getVerdi());
        }       
        if (game.getTerning(2).sjekkOmLåst()) {
            setTerningBildeLåst(terning3, game.getTerning(2).getVerdi());
        } else {
            setTerningBildeIkkeLåst(terning3, game.getTerning(2).getVerdi());
        }
        if (game.getTerning(3).sjekkOmLåst()) {
            setTerningBildeLåst(terning4, game.getTerning(3).getVerdi());
        } else {
            setTerningBildeIkkeLåst(terning4, game.getTerning(3).getVerdi());
        }
        if (game.getTerning(4).sjekkOmLåst()) {
            setTerningBildeLåst(terning5, game.getTerning(4).getVerdi());
        } else {
            setTerningBildeIkkeLåst(terning5, game.getTerning(4).getVerdi());
        }
    }

    private void setTerningBildeIkkeLåst(ImageView imageView, int verdi) {
        String bildePath = "/MittProsjekt/Images/Terning" + verdi + ".png";
        imageView.setImage(new Image(getClass().getResourceAsStream(bildePath)));
    }

    private void setTerningBildeLåst(ImageView imageView, int verdi) {
        String bildePath = "/MittProsjekt/Images/Terning" + verdi + "Låst.png";
        imageView.setImage(new Image(getClass().getResourceAsStream(bildePath)));
    }

}
