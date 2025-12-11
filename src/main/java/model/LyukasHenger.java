package model;

public class LyukasHenger extends TomorHenger {

    private double vastagsag;

    public LyukasHenger(double sugar, double magassag, double fajsuly, double vastagsag) {
        super(sugar, magassag, fajsuly);
        this.vastagsag = vastagsag;
    }


    public LyukasHenger(double sugar, double magassag, double vastagsag) {
        this(sugar, magassag, 1, vastagsag);
    }

    public double suly(){
     return 0;
    }
@Override
    public double terfogat(){
        MertaniHenger belso = new MertaniHenger(this.getSugar()-this.vastagsag, this.getMagassag());
        return super.terfogat()-belso.terfogat();
    }

    public double getVastagsag() {
        return vastagsag;
    }

    @Override
    public String toString() {
        return "LyukasHenger{" +
                ", sugar=" + getSugar() +
                ", magassag=" + getMagassag() +
                ", fajsuly=" + getFajsuly() +
                "vastagsag=" + vastagsag +
                '}';
    }

}
