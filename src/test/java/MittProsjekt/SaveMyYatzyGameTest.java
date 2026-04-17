package MittProsjekt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import MittProsjekt.Yatzy.SaveMyYatzyGame;
import MittProsjekt.Yatzy.YatzyGame;

public class SaveMyYatzyGameTest {
    
    private YatzyGame game;
    private SaveMyYatzyGame save;

    @BeforeEach
    public void setup() {
        YatzyGame game = new YatzyGame();
        this.game = game;
        SaveMyYatzyGame save = new SaveMyYatzyGame();
        this.save = save;
    }

    @Test
    public void testLoad() {
        YatzyGame loadedgame;
        try {
			loadedgame = save.load("test-save1");
		} catch (FileNotFoundException e) {
			fail("Could not load saved file");
			return;
		}
        assertEquals(game.toString(), loadedgame.toString());
    }

    @Test
    public void testFilSomIkkeFinnes() {
		assertThrows(FileNotFoundException.class, () -> game = save.load("IkkeEksisterendeFil"));
    }

    @Test
	public void testSave() throws FileNotFoundException {
        save.save("test-save2",game);
        YatzyGame loaded = save.load("test-save2");
        assertEquals(game.getPoeng(), loaded.getPoeng());
    }
}
