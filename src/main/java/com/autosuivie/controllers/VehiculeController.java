package com.autosuivie.controllers;

import com.autosuivie.models.Vehicule;
import com.autosuivie.services.VehiculeService;

import java.util.List;

public class VehiculeController {

    private VehiculeService vehiculeService;

    public VehiculeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    // ajouter un vehicule
    public void ajouter(Vehicule vehicule) {
        if (vehicule.getImmatriculation() == null || vehicule.getImmatriculation().isEmpty()) {
            System.out.println("L'immatriculation est obligatoire !");
            return;
        }
        vehiculeService.ajouter(vehicule);
        System.out.println("Vehicule ajouté");
    }

    // afficher tous les vehicules
    public void afficherTous() {
        List<Vehicule> liste = vehiculeService.afficherTous();

        if (liste.isEmpty()) {
            System.out.println("Aucun vehicule");
            return;
        }

        for (Vehicule v : liste) {
            System.out.println(v.getId() + " - " + v.getMarque() + " " + v.getModele()
                    + " - " + v.getImmatriculation() + " - " + v.getKmActuel() + " km");
        }
    }

    // modifier un vehicule
    public void modifier(Vehicule vehicule) {
        vehiculeService.modifier(vehicule);
        System.out.println("Vehicule modifié");
    }

    // changer le kilometrage
    public void mettreAjourKilometrage(int idVehicule, int nouveauKm) {
        if (nouveauKm < 0) {
            System.out.println("Kilometrage invalide !");
            return;
        }
        vehiculeService.mettreAjourKilometrage(idVehicule, nouveauKm);
        System.out.println("Kilometrage mis à jour");
    }

    // supprimer un vehicule
    public void supprimer(int idVehicule) {
        vehiculeService.supprimer(idVehicule);
        System.out.println("Vehicule supprimé");
    }
}