package MittProsjekt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import MittProsjekt.Yatzy.Spiller;

public class SpillerTest {
    
    @Test 
    public void testConstuctor() {
        Spiller spiller = new Spiller();
        assertEquals(0,spiller.getPoeng());
    }

    @Test
    public void testSettteOgGettere() {
        Spiller spiller = new Spiller();
        spiller.setBonus(true);
        assertEquals(true, spiller.getBonus());
        spiller.setPoengFørBonus(24);
        assertEquals(24, spiller.getPoengFørBonus());
        spiller.setPoeng(2,15);
        assertEquals(15, spiller.getPoengIndex(3));
    }
}
