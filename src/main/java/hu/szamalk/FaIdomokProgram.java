package hu.szamalk;

import hu.szamalk.idomok.FaIdom;
import hu.szamalk.idomok.Gomb;
import hu.szamalk.idomok.Hasab;

import java.util.ArrayList;


public class FaIdomokProgram {
    private ArrayList<FaIdom> idomok;

    public FaIdomokProgram() {
        this.idomok = new ArrayList<>();
    }

    public ArrayList<FaIdom> getLista() {
        return idomok;
    }

    public void ujIdom(FaIdom idom) {
        idomok.add(idom);
    }

    public double osszSuly() {
        double osszesen = 0;
        for (FaIdom idom : idomok) {
            osszesen += idom.suly(); // Itt már működik az örökölt suly()
        }
        return osszesen;
    }

    public double gombokOsszSuly() {
        double osszesen = 0;
        for (FaIdom idom : idomok) {
            // Megnézzük, hogy az adott idom Gömbe-e
            if (idom instanceof Gomb) {
                osszesen += idom.suly();
            }
        }
        return osszesen;
    }

    public FaIdom minV() {
        if (idomok.isEmpty()) return null;
        FaIdom min = idomok.get(0);
        for (FaIdom idom : idomok) {
            if (idom.terfogat() < min.terfogat()) {
                min = idom;
            }
        }
        return min;
    }

    public FaIdom maxV() {
        if (idomok.isEmpty()) return null;
        FaIdom max = idomok.get(0);
        for (FaIdom idom : idomok) {
            if (idom.terfogat() > max.terfogat()) {
                max = idom;
            }
        }
        return max;
    }

    public void run() {
        // Ide jöhet a tesztelés: példányosítás, kiíratás
        System.out.println("Össz súly: " + osszSuly());
        System.out.println("Gömbök súlya: " + gombokOsszSuly());
        System.out.println("Legkisebb térfogatú idom: " + minV());
        System.out.println("Legnagyobb térfogatú idom: " + maxV());
    }

    public static void main(String[] args) {

        FaIdomokProgram programLogika = new FaIdomokProgram();


        Gomb g1 = new Gomb(2.5);
        Gomb g2 = new Gomb(5.0);
        Gomb g3 = new Gomb(3.0);

        Hasab h1 = new Hasab(2.0,3.1, 5.5);


        programLogika.ujIdom(g1);
        programLogika.ujIdom(g2);
        programLogika.ujIdom(g3);
        programLogika.ujIdom(h1);


        programLogika.run();
    }
}