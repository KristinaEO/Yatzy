package MittProsjekt.Yatzy;

import java.util.Random;

public class Terning {
    
    private int verdi; 
    private boolean låst; 

    public Terning(boolean låst) {
        Random random = new Random();
        this.verdi = random.nextInt(6) + 1;
        this.låst = låst; 
    }

    public Terning(int verdi, boolean låst) {
        if (verdi > 6 || verdi < 1) {
            throw new IllegalArgumentException("Må være mellom 1 og 6"); //finne ut hvordan dette skrives til bruker
        }
        this.verdi = verdi; 
        this.låst = låst; 
    }

    public int getVerdi() {
        return verdi;
    }

    public void setVerdi(int verdi) {
        if (verdi > 6 || verdi < 1) {
            throw new IllegalArgumentException("Må være mellom 1 og 6"); //finne ut hvordan dette skrives til bruker
        }
        this.verdi = verdi;
    }

    public void lås() {
        this.låst = true;
    }

    public void låsopp() {
        this.låst = false;
    }

    public boolean sjekkOmLåst() {
        return this.låst;
    }

    public void kastTerning() {
        if (this.låst) {
            return; 
        }
        Random random = new Random();
        this.verdi = random.nextInt(6) + 1;
    }
    
}
