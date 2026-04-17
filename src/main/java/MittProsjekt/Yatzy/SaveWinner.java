package MittProsjekt.Yatzy;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class SaveWinner implements Saves{
    
    public File getFile(String filename) {
	    return new File(filename + ".txt");
	}

    public void save(String filename, YatzyGame game) throws FileNotFoundException{
        try (PrintWriter writer = new PrintWriter(getFile(filename))) {
            Spiller spiller1 = game.getSpiller1();
            Spiller spiller2 = game.getSpiller2();
            if (spiller1.getTotalPoeng() > spiller2.getTotalPoeng()) {
                writer.println(1);
            }
            else if (spiller2.getTotalPoeng() > spiller1.getTotalPoeng()) {
                writer.println(2);
            }
            else {
                writer.println(0);
            }
        }
    }

    public int loadWinner(String filename) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(getFile(filename))) {
            if (!scanner.hasNextLine()) {
                return 0; 
            }
            int winner = Integer.parseInt(scanner.nextLine());
            return winner;
        }
    }
}