package MittProsjekt.Yatzy;

import java.util.ArrayList;

public class Spiller {
    
    private ArrayList<Integer> poeng = new ArrayList<>();
    private boolean bonus = false; 
    private int PoengFørBonus = 0;
    private int totalPoeng = 0;

    public Spiller() {
        for (int i = 0; i < 15; i++) {
            poeng.add(0);
        }
    }

    public void setPoengFørBonus(int poengFørBonus) {
        this.PoengFørBonus = poengFørBonus;
    }

    public int getPoengFørBonus() {
        return this.PoengFørBonus;
    }

    public void setTotalPoeng(int totalPoeng) {
        this.totalPoeng = totalPoeng;
    }

    public int getTotalPoeng() {
        return this.totalPoeng;
    }

    public void setBonus(boolean bonus) {
        this.bonus = bonus;
    }

    public boolean getBonus() {
        return this.bonus;
    }

    public ArrayList<Integer> getPoeng() {
        return poeng;
    }

    public void setPoeng(int index, int poeng) {
        this.poeng.set(index,poeng);
    }

    public int getPoengIndex(int index) {
        return this.poeng.get(index);
    }
}
