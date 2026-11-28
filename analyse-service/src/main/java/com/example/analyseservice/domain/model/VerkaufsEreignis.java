package com.example.analyseservice.domain.model;

public class VerkaufsEreignis {

    private Long produktId;
    private String produktName;
    private int menge;
    private double einzelPreis;


    //  Konstruktoren, Getter und Setter
    public VerkaufsEreignis(Long produktId, String produktName, int menge, double einzelPreis) {
        this.produktId = produktId;
        this.produktName = produktName;
        this.menge = menge;
        this.einzelPreis = einzelPreis;
    }

    public double getGesamtUmsatz() {
        return menge * einzelPreis;
    }

    //  ... Getter und Setter ...
    public Long getProduktId() {
        return produktId;
    }
    public String getProduktName() {
        return produktName;
    }
    public int getMenge() {
        return menge;
    }
    public double getEinzelPreis() {
        return einzelPreis;
    }
}

