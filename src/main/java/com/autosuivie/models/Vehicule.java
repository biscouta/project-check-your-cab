package com.autosuivie.models;

import java.time.LocalDate;

public class Vehicule {

    private int id;
    private String marque;
    private String modele;
    private String immatriculation;
    private int annee;
    private int kmActuel;
    private int kmInitial;
    private LocalDate dateAjout;

    public Vehicule() {
    }

    public Vehicule(String marque, String modele,
                    String immatriculation, int annee,
                    int kmActuel, int kmInitial,
                    LocalDate dateAjout) {

        this.marque = marque;
        this.modele = modele;
        this.immatriculation = immatriculation;
        this.annee = annee;
        this.kmActuel = kmActuel;
        this.kmInitial = kmInitial;
        this.dateAjout = dateAjout;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public String getMarque() {

        return marque;
    }

    public void setMarque(String marque) {

        this.marque = marque;
    }

    public String getModele() {

        return modele;
    }

    public void setModele(String modele) {

        this.modele = modele;
    }

    public String getImmatriculation() {

        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {

        this.immatriculation = immatriculation;
    }

    public int getAnnee() {

        return annee;
    }

    public void setAnnee(int annee) {

        this.annee = annee;
    }

    public int getKmActuel() {

        return kmActuel;
    }

    public void setKmActuel(int kmActuel) {

        this.kmActuel = kmActuel;
    }

    public int getKmInitial() {

        return kmInitial;
    }

    public void setKmInitial(int kmInitial) {

        this.kmInitial = kmInitial;
    }

    public LocalDate getDateAjout() {

        return dateAjout;
    }

    public void setDateAjout(LocalDate dateAjout) {

        this.dateAjout = dateAjout;
    }
}