package model;

public class TomorHenger extends MertaniHenger {
    private double fajsuly;

    public TomorHenger(double sugar, double magassag, double fajsuly) {
        super(sugar, magassag);
        this.fajsuly = fajsuly;
    }
    public TomorHenger(double sugar, double magassag) {
        this(sugar, magassag,1);
    }

    public double getFajsuly() {
        return fajsuly;
    }

    private double suly(){
        return terfogat()*getFajsuly();
    }

    @Override
    public String toString() {
        return "TomorHenger{" +
                ", sugar=" + getSugar() +
                ", magassag=" + getMagassag() +
                "fajsuly=" + fajsuly +
                '}';
    }


}
