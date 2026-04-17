package MittProsjekt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import MittProsjekt.Yatzy.Terning;
import MittProsjekt.Yatzy.Utregninger;

public class UtregningerTest {

    List<Terning> terninger;
    
    @BeforeEach
    public void setup() {
        Terning terning1 = new Terning(5,false);
        Terning terning2 = new Terning(6,false);
        Terning terning3 = new Terning(6,false);
        Terning terning4 = new Terning(1,false);
        Terning terning5 = new Terning(3,false);
        terninger.add(terning1);
        terninger.add(terning2);
        terninger.add(terning3);
        terninger.add(terning4);
        terninger.add(terning5);
    }

    @Test 
    public void testAntall() {
        Utregninger utregninger = new Utregninger();
        assertEquals(2,utregninger.tellAntall(6, terninger));
        assertEquals(1, utregninger.tellAntall(5, terninger));
        assertEquals(0, utregninger.tellAntall(4, terninger));
        List<Terning> terningTom = new ArrayList<Terning>();
        assertThrows(IllegalArgumentException.class, () -> {utregninger.tellAntall(0, terningTom);});
        assertThrows(IllegalArgumentException.class, () -> {utregninger.tellAntall(7, terninger);});
    }

    @Test
    public void testSumLike() {
        Utregninger utregninger = new Utregninger();
        assertEquals(12, utregninger.sumlike(terninger,2));
        assertEquals(0, utregninger.sumlike(terninger,3));
        List<Terning> terningTom = new ArrayList<Terning>();
        assertThrows(IllegalArgumentException.class, () -> {utregninger.sumlike(terningTom, 2);});
    }

    @Test
    public void testSumEtPar() {
        Utregninger utregninger = new Utregninger();
        assertEquals(12,utregninger.sumEtpar(terninger));
    }

}
