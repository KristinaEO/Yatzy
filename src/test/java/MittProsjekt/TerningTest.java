package MittProsjekt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import MittProsjekt.Yatzy.Terning;

public class TerningTest {
    
    @Test
	public void testConstructor1() {
        Terning terning = new Terning(false);
        assertEquals(false , terning.sjekkOmLåst());
        assertEquals(true, terning.getVerdi() > 0 && terning.getVerdi() < 7);
    }

    @Test
    public void testConstuctor2() {
        Terning terning = new Terning(5,false);
        assertEquals(false, terning.sjekkOmLåst());
        assertEquals(5, terning.getVerdi());
    }

    @Test
    public void testlaas() {
        Terning terning = new Terning(false);
        assertEquals(false, terning.sjekkOmLåst());
        terning.lås();
        assertEquals(true, terning.sjekkOmLåst());
        terning.låsopp();
        assertEquals(false, terning.sjekkOmLåst());
    }

    @Test 
    public void testFeil() {
        Terning terning = new Terning(false);
        assertThrows(IllegalArgumentException.class, () -> {terning.setVerdi(7);});
    }

}
