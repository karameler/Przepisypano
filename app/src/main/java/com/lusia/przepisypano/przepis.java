package com.lusia.przepisypano;

import com.lusia.przepisypano.R;

public class przepis {
    public String getNazwaPRzepisu() {
        return nazwaPRzepisu;
    }

    public void setNazwaPRzepisu(String nazwaPRzepisu) {
        this.nazwaPRzepisu = nazwaPRzepisu;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getSkładkiki() {
        return składkiki;
    }

    public void setSkładkiki(String składkiki) {
        this.składkiki = składkiki;
    }

    public int getIdOkrazka() {
        return idOkrazka;
    }

    public void setIdOkrazka(int idOkrazka) {
        this.idOkrazka = idOkrazka;
    }

    public String getKategorie() {
        return kategorie;
    }

    public void setKategorie(String kategorie) {
        this.kategorie = kategorie;
    }

    public przepis(String nazwaPRzepisu) {
        this.nazwaPRzepisu = nazwaPRzepisu;
        kategorie = "ciasteczka";
        składkiki="";
        opis="";
        idOkrazka = R.drawable.rat;
    }

    public przepis(String nazwaPRzepisu, String opis, String składkiki, int idOkrazka, String kategorie) {
        this.nazwaPRzepisu = nazwaPRzepisu;
        this.opis = opis;
        this.składkiki = składkiki;
        this.idOkrazka = idOkrazka;
        this.kategorie = kategorie;
    }

    private String nazwaPRzepisu;

    @Override
    public String toString() {
        return "przepis{" +
                "nazwaPRzepisu='" + nazwaPRzepisu + '\'' +
                '}';
    }

    private String kategorie;
    private int idOkrazka;
    private String składkiki;
    private String opis;
}
