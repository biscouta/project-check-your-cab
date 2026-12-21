package com.autosuivie.models;

import java.time.LocalDate;

public class Entretien {

    private int id;
    private LocalDate dateEntretien;
    private int km;
    private double prix;
    private String garage;
    private int vehiculeId;
    private int typeId;

    public Entretien() {
    }

    public Entretien(LocalDate dateEntretien, int km,
                     double prix, String garage,
                     int vehiculeId, int typeId) {

        this.dateEntretien = dateEntretien;
        this.km = km;
        this.prix = prix;
        this.garage = garage;
        this.vehiculeId = vehiculeId;
        this.typeId = typeId;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public LocalDate getDateEntretien() {

        return dateEntretien;
    }

    public void setDateEntretien(LocalDate dateEntretien) {

        this.dateEntretien = dateEntretien;
    }

    public int getKm() {

        return km;
    }

    public void setKm(int km) {

        this.km = km;
    }

    public double getPrix() {

        return prix;
    }

    public void setPrix(double prix) {

        this.prix = prix;
    }

    public String getGarage() {

        return garage;
    }

    public void setGarage(String garage) {

        this.garage = garage;
    }

    public int getVehiculeId() {

        return vehiculeId;
    }

    public void setVehiculeId(int vehiculeId) {

        this.vehiculeId = vehiculeId;
    }

    public int getTypeId() {

        return typeId;
    }

    public void setTypeId(int typeId) {

        this.typeId = typeId;
    }
}