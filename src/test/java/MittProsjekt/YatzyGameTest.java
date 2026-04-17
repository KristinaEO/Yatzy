package MittProsjekt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import MittProsjekt.Yatzy.Spiller;
import MittProsjekt.Yatzy.Terning;
import MittProsjekt.Yatzy.YatzyGame;

public class YatzyGameTest {
    
    @Test
    public void testController() {
        YatzyGame game = new YatzyGame();
        assertEquals(0,game.getRunde());
        assertEquals(false,game.getSpillOver());
        Spiller spiller = game.getSpiller1();
        assertEquals(spiller, game.getAktivSpiller());
        List<Terning> terninger = game.getTerninger();
        assertEquals(5,terninger.size());
    }

    @Test 
    public void testKategori() {
        YatzyGame game = new YatzyGame();
        assertEquals("Enerer", game.getKategori());
        game.setRundeEnOpp();
        assertEquals("Toere", game.getKategori());
        List<String> kategorier = game.getKategorier();
        assertEquals(15, kategorier.size());
    }

    @Test
    public void testTerningKlikk() {
        YatzyGame game = new YatzyGame();
        Terning terning = new Terning(false);
        assertEquals(false, terning.sjekkOmLåst());
        game.terningKlikk(terning);
        assertEquals(true, terning.sjekkOmLåst());
    }

    @Test
    public void testRunde() {
        YatzyGame game = new YatzyGame();
        List<Terning> terninger = game.getTerninger();
        game.setAntallGjenståendeKast(0);
        assertEquals(terninger, game.runde());
        game.setAntallGjenståendeKast(2);
        assertNotEquals(terninger,game.runde());
    }

    @Test
    public void testByttSpiler() {
        YatzyGame game = new YatzyGame();
        Spiller spiller1 = game.getSpiller1();
        Spiller spiller2 = game.getSpiller2();
        assertEquals(spiller1, game.getAktivSpiller());
        game.byttSpiller();
        assertEquals(spiller2, game.getAktivSpiller());
    }

}
