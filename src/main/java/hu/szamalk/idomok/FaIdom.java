package hu.szamalk.idomok;

public abstract class FaIdom {
    private static double fajsuly = 0.8;

    public abstract double terfogat();

    public static double getFajsuly() {
        return fajsuly;
    }

    public double suly(){
        return terfogat()*fajsuly;
    }

    @Override
    public String toString() {
        return "FaIdom (fajsúly: " + fajsuly + ")";
    }
}
