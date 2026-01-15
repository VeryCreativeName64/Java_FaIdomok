import idomok.Gomb;
import idomok.Hasab;

public class Program {
    public static void main(String[] args) {

        FaIdomok programLogika = new FaIdomok();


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
