package MittProsjekt.Yatzy;

import java.util.List;

public class Utregninger {

    public int tellAntall(int måltall, List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }
        if (måltall < 1 || måltall > 6) {
            throw new IllegalArgumentException("Måltall må være en verdi fra 1-6");
        }
        int sum = 0;
        for (Terning terning: terninger) {
            if (terning.getVerdi() == måltall) {
                sum += 1;
            }
        }
        return sum;
    }

    public int sumTall(int måltall, List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }
        if (måltall < 1 || måltall > 6) {
            throw new IllegalArgumentException("Måltall må være en verdi fra 1-6");
        }
        int sum = 0;
        for (Terning terning: terninger) {
            if (terning.getVerdi() == måltall) {
                sum += måltall;
            }
        }
        return sum;
    }

    public int sumlike(List<Terning> terninger, int antallLike) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }
        int enere = tellAntall(1,terninger);
        int toere = tellAntall(2,terninger);
        int treere = tellAntall(3,terninger);
        int firere = tellAntall(4,terninger);
        int femere = tellAntall(5,terninger);
        int seksere = tellAntall(6,terninger);

        if (seksere >= antallLike) {
            return antallLike*6;
        }
        if (femere >= antallLike) {
            return antallLike*5;
        }
        if (firere >= antallLike) {
            return antallLike*4;
        }
        if (treere >= antallLike) {
            return antallLike*3;
        }
        if (toere >= antallLike) {
            return antallLike*2;
        }
        if (enere >= antallLike) {
            return antallLike*1;
        }
        return 0;
    }

    public int sumEtpar(List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }
        int enere = tellAntall(1,terninger);
        int toere = tellAntall(2,terninger);
        int treere = tellAntall(3,terninger);
        int firere = tellAntall(4,terninger);
        int femere = tellAntall(5,terninger);
        int seksere = tellAntall(6,terninger);

        if (seksere >= 2) {
            return 6*2;
        }
        if (femere >= 2) {
            return 5*2;
        }
        if (firere >= 2) {
            return 4*2;
        }
        if (treere >= 2) {
            return 3*2;
        }
        if (toere >= 2) {
            return 2*2;
        }
        if (enere >= 2) {
            return 1*2;
        }
        return 0;
    }

    public int sumFørBonus(Spiller spiller) {
        if (spiller.getPoeng().size() < 6) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < 6; i++) {
            sum += spiller.getPoengIndex(i);
        }
        return sum;
    }

    public int sumToPar(List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }

        int par1 = sumlike(terninger, 2);

        if (par1 == 0) {
            return 0;
        }

        int par1tall = par1/2;

        if (tellAntall(par1tall, terninger) >= 4)
            return par1tall*4;

        int enere = tellAntall(1,terninger);
        int toere = tellAntall(2,terninger);
        int treere = tellAntall(3,terninger);
        int firere = tellAntall(4,terninger);
        int femere = tellAntall(5,terninger);
        int seksere = tellAntall(6,terninger);

        if (6 != par1tall || seksere >= 2) {
            return 6*2+par1;
        }
        if (5 != par1tall || femere >= 2) {
            return 5*2+par1;
        }
        if (4 != par1tall || firere >= 2) {
            return 4*2+par1;
        }
        if (3 != par1tall || treere >= 2) {
            return 3*2+par1;
        }
        if (2 != par1tall || toere >= 2) {
            return 2*2+par1;
        }
        if (1 != par1tall || enere >= 2) {
            return 1*2+par1;
        }
        return 0;
    }

    public int sumLitenStraight(List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }

        int enere = tellAntall(1,terninger);
        int toere = tellAntall(2,terninger);
        int treere = tellAntall(3,terninger);
        int firere = tellAntall(4,terninger);
        int femere = tellAntall(5,terninger);

        if (enere == toere && toere == treere && treere == firere && firere == femere) {
            return 15;
        }
        return 0;
    }

    public int sumStorStraight(List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }

        int toere = tellAntall(2,terninger);
        int treere = tellAntall(3,terninger);
        int firere = tellAntall(4,terninger);
        int femere = tellAntall(5,terninger);
        int seksere = tellAntall(6,terninger);

        if (toere == treere && treere == firere && firere == femere && femere == seksere) {
            return 20;
        }
        return 0;
    }

    public int sumHus(List<Terning> terninger) {
        if (terninger.isEmpty()) {
            throw new IllegalArgumentException("Terninger er tom");
        }
        int tak = sumlike(terninger, 3);
        if (tak == 0) {
            return 0;
        }

        int bruktTall = tak/3;

        if (tellAntall(bruktTall, terninger) == 5)
            return bruktTall*5;

        int enere = tellAntall(1,terninger);
        int toere = tellAntall(2,terninger);
        int treere = tellAntall(3,terninger);
        int firere = tellAntall(4,terninger);
        int femere = tellAntall(5,terninger);
        int seksere = tellAntall(6,terninger);

        if (6 != bruktTall || seksere >= 2) {
            return 6*2+tak;
        }
        if (5 != bruktTall || femere >= 2) {
            return 5*2+tak;
        }
        if (4 != bruktTall || firere >= 2) {
            return 4*2+tak;
        }
        if (3 != bruktTall || treere >= 2) {
            return 3*2+tak;
        }
        if (2 != bruktTall || toere >= 2) {
            return 2*2+tak;
        }
        if (1 != bruktTall || enere >= 2) {
            return 1*2+tak;
        }
        return 0;
    }

    public int sumSjanse(List<Terning> terninger) {
        int sum = 0;
        
        for (Terning terning: terninger) {
            sum += terning.getVerdi();
        }

        return sum;
    }

    public int sumTot(Spiller spiller) {
        int sum = 0;
        
        for (int tall: spiller.getPoeng()) {
            sum += tall;
        }

        return sum;
    }
}
