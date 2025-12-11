package org.example;

import model.LyukasHenger;
import model.MertaniHenger;
import model.TomorHenger;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private List<MertaniHenger> hengerek;

    public Main(){
    }

    public double atlagTerfogat(){
        return 0;
    }
    public double csovekSulya(){
        return 0;
    }
    public void run(){
        MertaniHenger mh1 = new MertaniHenger(1,1);
        MertaniHenger mh2 = new MertaniHenger(2,2);
        MertaniHenger th = new TomorHenger(1,2);
        MertaniHenger ly = new LyukasHenger(1,1,0.3);
        hengerek.add(mh1);
        hengerek.add(mh2);
        hengerek.add(th);
        hengerek.add(ly);
        System.out.println("V: "+ly.terfogat());
        int db= MertaniHenger.getHengerDarab();

        System.out.printf("Hengerek: %d db: /n", db);
        for (MertaniHenger henger:hengerek){
            System.out.println(henger);
        };
        System.out.println("Hengerek: átlag térfogata: " + atlagTerfogat());
        System.out.println("Csövek súlya: " + csovekSulya());

    }
    private List<MertaniHenger>lista(){
        return new ArrayList<>();
    }
    public static void main(String[] args) {
        new Main().run();
    }
}