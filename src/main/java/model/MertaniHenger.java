package model;

public class MertaniHenger {

    private static int hengerDarab=0;
    private double sugar;
    private double magassag;

    public MertaniHenger(double sugar, double magassag) {
        this.sugar = sugar;
        this.magassag = magassag;
        hengerDarab++;
    }

    public static void HengerDarabCsokkent(){
        MertaniHenger.hengerDarab--;
    }
    public static int getHengerDarab() {
        return hengerDarab;
    }

    public double getSugar() {
        return sugar;
    }

    public double getMagassag() {
        return magassag;
    }

    public double terfogat(){
        return Math.pow(sugar,2)*Math.PI*magassag;
    }

    @Override
    public String toString() {
        return "MertaniHenger{" +
                "hengerDarab=" + hengerDarab +
                ", sugar=" + sugar +
                ", magassag=" + magassag +
                '}';
    }


}
