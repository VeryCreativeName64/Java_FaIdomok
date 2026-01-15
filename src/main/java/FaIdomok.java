import idomok.FaIdom;
import idomok.Gomb;
import idomok.Hasab;
import java.util.ArrayList;
import java.util.List;


public class FaIdomok {
    private List<FaIdom> idomok;

    public FaIdomok() {
        this.idomok = new ArrayList<>();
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

    public double osszGombSuly() {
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
        System.out.println("Gömbök súlya: " + osszGombSuly());
        System.out.println("Legkisebb térfogatú idom: " + minV());
        System.out.println("Legnagyobb térfogatú idom: " + maxV());
    }
}
