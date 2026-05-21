package com.lusia.przepisypano;

import java.util.ArrayList;

public class repozytoriumprzepisow {
    private static ArrayList<przepis> przepisy;
    public  static  void wygenerujPrzepisy(){
        przepisy = new ArrayList<>();
        /*przepisy.add(new przepis("mafin", "ciasto", "szczur","delikates prosto z francji"+R.drawable.rat));
        przepisy.add(new przepis("baba", "napój", "marcepan","z cukierni ukradłem"));
        przepisy.add(new przepis("ciastko", "ciasteczko", "czekolada","przypiekły sie"));
        przepisy.add(new przepis("ciacho", "desery", "truskawka","od babci, nawet dobre"));*/

        przepisy.add(new przepis("mafin"+R.drawable.rat));
        przepisy.add(new przepis("baba"+R.drawable.baba));
        przepisy.add(new przepis("ciastko"+R.drawable.ciacho));
        przepisy.add(new przepis("ciacho"+R.drawable.images));
    }
    public static ArrayList<przepis> zwrocPrzepisy(){
        wygenerujPrzepisy();
        return przepisy;
    }
}
