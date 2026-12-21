package com.autosuivie.models;

public class TypeEntretien {

    private int id;
    private String nom;
    private int frequenceKm;
    private int frequenceMois;

    public TypeEntretien() {
    }

    public TypeEntretien(String nom, int frequenceKm, int frequenceMois) {
        this.nom = nom;
        this.frequenceKm = frequenceKm;
        this.frequenceMois = frequenceMois;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public String getNom() {

        return nom;
    }

    public void setNom(String nom) {

        this.nom = nom;
    }

    public int getFrequenceKm() {

        return frequenceKm;
    }

    public void setFrequenceKm(int frequenceKm) {

        this.frequenceKm = frequenceKm;
    }

    public int getFrequenceMois() {

        return frequenceMois;
    }

    public void setFrequenceMois(int frequenceMois) {

        this.frequenceMois = frequenceMois;
    }
}