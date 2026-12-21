package com.autosuivie.models;

import java.time.LocalDate;

public class Alerte {

    private int id;
    private String message;
    private int prochainKm;
    private LocalDate prochaineDate;
    private StatutAlerte statut;
    private int vehiculeId;
    private int typeId;

    public Alerte() {
    }

    public Alerte(String message, int prochainKm,
                  LocalDate prochaineDate,
                  StatutAlerte statut,
                  int vehiculeId, int typeId) {

        this.message = message;
        this.prochainKm = prochainKm;
        this.prochaineDate = prochaineDate;
        this.statut = statut;
        this.vehiculeId = vehiculeId;
        this.typeId = typeId;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public String getMessage() {

        return message;
    }

    public void setMessage(String message) {

        this.message = message;
    }

    public int getProchainKm() {

        return prochainKm;
    }

    public void setProchainKm(int prochainKm) {

        this.prochainKm = prochainKm;
    }

    public LocalDate getProchaineDate() {

        return prochaineDate;
    }

    public void setProchaineDate(LocalDate prochaineDate) {

        this.prochaineDate = prochaineDate;
    }

    public StatutAlerte getStatut() {

        return statut;
    }

    public void setStatut(StatutAlerte statut) {

        this.statut = statut;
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