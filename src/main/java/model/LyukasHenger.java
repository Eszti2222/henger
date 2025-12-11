package model;

public class LyukasHenger extends TomorHenger {


    public LyukasHenger(double sugar, double magassag, double falVast, double fajsuly, double falVast1) {
        super(sugar, magassag, falVast);
        this.fajsuly = fajsuly;
        this.falVast = falVast1;
    }

    private double fajsuly;
    private double falVast;


    public double getFajsuly() {
        return fajsuly;
    }

    public double suly(){
     return 0;
    }

    public double terfogat(){
        return 0;
    }


}
