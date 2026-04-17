package MittProsjekt.Yatzy;

import java.util.ArrayList;
import java.util.List;

public class YatzyGame extends Spiller{

    private List<String> kategorier = List.of("Enere", "Toere", "Treere", "Firere", "Femere", "Seksere", "Par", "Topar", "TreLike", "FireLike", "LitenStraight", "StorStraight", "Hus", "Sjanse","Yatzy");
    private int runde = 0;
    private Spiller spiller1;
    private Spiller spiller2;
    private Spiller aktivSpiller;
    private List<Terning> terninger = new ArrayList<>();
    private int antallGjenståendeKast = 2;
    private boolean spillOver = false;

    public YatzyGame() {

        Spiller spiller1 = new Spiller();
        Spiller spiller2 = new Spiller();

        this.spiller1 = spiller1;
        this.spiller2 = spiller2;
        this.runde = 0;
        this.spillOver = false;

        for (int i = 0; i < 5; i++) {
            terninger.add(new Terning(false));
        }

        this.aktivSpiller = spiller1;
    }

    public String getKategori() {
        if (this.runde >= 15) {
            this.spillOver = true;
            return "Spillet er over";
        }
        return this.kategorier.get(this.runde);
    }

    public List<String> getKategorier() {
        return this.kategorier;
    }

    public void terningKlikk(Terning terning) {
        if (terning.sjekkOmLåst()) {
            terning.låsopp();
            return;
        }
        terning.lås();
    }

    public Terning getTerning(int index) {
        return terninger.get(index);
    }

    public List<Terning> getTerninger() {
        return this.terninger;
    }

    public List<Terning> runde() {
        if (antallGjenståendeKast < 1) {
            return this.terninger;
        }
        if (antallGjenståendeKast > 0) {
            for (Terning terning: this.terninger) {
                terning.kastTerning();
            }
        }
        this.antallGjenståendeKast --;
        return this.terninger;
    }

    public void byttSpiller() {
        if (this.aktivSpiller == spiller1) {
            this.aktivSpiller = spiller2;
        } else {
            this.aktivSpiller = spiller1;
        }
    }

    public int getAktivSpillerNum() {
        if (aktivSpiller == spiller1) {
            return 1;
        }
        return 2;
    }

    public Spiller getAktivSpiller() {
        return this.aktivSpiller;
    }

    public void setAktivSpiller(Spiller aktivSpiller) {
        this.aktivSpiller = aktivSpiller;
    }

    public Spiller getSpiller1() {
        return this.spiller1;
    }

    public Spiller getSpiller2() {
        return this.spiller2;
    }   

    public int getAntallGjenståendeKast() {
        return antallGjenståendeKast;
    }

    public void setAntallGjenståendeKast(int antallGjenståendeKast) {
        this.antallGjenståendeKast = antallGjenståendeKast;
    }

    public void setRunde(int runde) {
        this.runde = runde;
    }

    public int getRunde() {
        return runde;
    }

    public void setRundeEnOpp() {
        this.runde += 1;
    }

    public void låsOppAlleTerninger() {
        for (Terning terning: this.terninger) {
            terning.låsopp();
        }
    }

    public void setSpillOver(boolean spillOver) {
        this.spillOver = spillOver;
    }

    public boolean getSpillOver() {
        return spillOver;
    }
    
    public void setBonus(Spiller spiller) {
        if (spiller.getPoengIndex(0) + spiller.getPoengIndex(1) + spiller.getPoengIndex(2) + spiller.getPoengIndex(3) + spiller.getPoengIndex(4) + spiller.getPoengIndex(5) >= 63) {
            spiller.setBonus(true);
        }
    }

}
