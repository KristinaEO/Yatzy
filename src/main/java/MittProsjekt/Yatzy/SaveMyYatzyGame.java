package MittProsjekt.Yatzy;

import java.io.PrintWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SaveMyYatzyGame implements Saves {

    public File getFile(String filename) {
	    return new File(filename + ".txt");
	}
    
    @Override
    public void save(String filename, YatzyGame game) throws FileNotFoundException{
        try (PrintWriter writer = new PrintWriter(getFile(filename))) {
            for (Terning terning : game.getTerninger()) {
                writer.println(terning.sjekkOmLåst());                   
                writer.println(terning.getVerdi());
            }
		    writer.println(game.getAktivSpillerNum());
		    writer.println(game.getAntallGjenståendeKast());
            writer.println(game.getRunde());                
            Spiller spiller1 = game.getSpiller1();
            Spiller spiller2 = game.getSpiller2();
            for (int poeng: spiller1.getPoeng()) {
                writer.println(poeng);
            }
            for (int poeng: spiller2.getPoeng()) {
                writer.println(poeng);
            }
            writer.println(spiller1.getPoengFørBonus());
            writer.println(spiller2.getPoengFørBonus());
            writer.println(spiller1.getBonus());
            writer.println(spiller2.getBonus());
            writer.println(spiller1.getTotalPoeng());
            writer.println(spiller2.getTotalPoeng());   
            System.out.println("Lagring ferdig i fil" + getFile(filename).getAbsolutePath());
        }
    }

    public void SkrivOverFil(String filename) throws FileNotFoundException {
        try (PrintWriter writer = new PrintWriter(getFile(filename))) {
            writer.print("");
        }
    }
    
    public YatzyGame load(String filename) throws FileNotFoundException{
        try (Scanner scanner = new Scanner(getFile(filename))) {
            YatzyGame game = new YatzyGame();

            if (!scanner.hasNextLine()) {
                    return null; 
                }  
            for (int i = 0; i < 5; i++) {
                boolean låst = Boolean.parseBoolean(scanner.nextLine());
                int verdi = Integer.parseInt(scanner.nextLine());
                if (låst) {
                    game.getTerning(i).lås();
                } else {
                    game.getTerning(i).låsopp();
                }
                game.getTerning(i).setVerdi(verdi);
            }

            int aktivSpillerNum = Integer.parseInt(scanner.nextLine());

            int antallGjenståendeKast = Integer.parseInt(scanner.nextLine());

            int runde = Integer.parseInt(scanner.nextLine());

            List<Integer> poengListe1 = new ArrayList<>();
            for (int i = 0; i < 15; i++) {
                poengListe1.add(Integer.parseInt(scanner.nextLine()));
            }

            List<Integer> poengListe2 = new ArrayList<>();
            for (int j = 0; j < 15; j++) {
                poengListe2.add(Integer.parseInt(scanner.nextLine()));
            }

            Spiller spiller1 = game.getSpiller1();
            Spiller spiller2 = game.getSpiller2();

            for (int l = 0; l < 15; l++) {
                spiller1.setPoeng(l, poengListe1.get(l));
                spiller2.setPoeng(l, poengListe2.get(l));
            }

            int poengFørBonus1 = Integer.parseInt(scanner.nextLine());
            int poengFørBonus2 = Integer.parseInt(scanner.nextLine());
            spiller1.setPoengFørBonus(poengFørBonus1);
            spiller2.setPoengFørBonus(poengFørBonus2);

            boolean bonus1 = Boolean.parseBoolean(scanner.nextLine());
            boolean bonus2 = Boolean.parseBoolean(scanner.nextLine());
            spiller1.setBonus(bonus1);
            spiller2.setBonus(bonus2);

            int totalPoeng1 = Integer.parseInt(scanner.nextLine());
            int totalPoeng2 = Integer.parseInt(scanner.nextLine());
            spiller1.setTotalPoeng(totalPoeng1);
            spiller2.setTotalPoeng(totalPoeng2);

            game.setRunde(runde);
            game.setAntallGjenståendeKast(antallGjenståendeKast);
            if (aktivSpillerNum == 1) {
                game.setAktivSpiller(spiller1);
            } else {
                game.setAktivSpiller(spiller2);
            }
            System.out.println("Lading ferdig fra fil" + getFile(filename).getAbsolutePath());

            System.out.println("Leter etter fil her: " + getFile(filename).getAbsolutePath());
            System.out.println("Finnes fila? " + getFile(filename).exists());   
            return game;
        }
        
    }

    public static void main(String[] args) throws FileNotFoundException {
        YatzyGame game = new YatzyGame();
        SaveMyYatzyGame saveManager = new SaveMyYatzyGame();
        saveManager.save("Saves", game);
        saveManager.load("Saves");
    }
}
