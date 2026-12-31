package com.autosuivie.controllers;

import com.autosuivie.models.Entretien;
import com.autosuivie.services.EntretienService;

import java.util.List;

public class EntretienController {

    private EntretienService entretienService;

    public EntretienController(EntretienService entretienService) {
        this.entretienService = entretienService;
    }

    // enregistrer un entretien
    public void enregistrer(Entretien entretien) {
        if (entretien.getDateEntretien() == null) {
            System.out.println("La date est obligatoire !");
            return;
        }
        if (entretien.getKm() < 0 || entretien.getPrix() < 0) {
            System.out.println("Le km et le prix doivent etre positifs !");
            return;
        }
        entretienService.enregistrer(entretien);
        System.out.println("Entretien enregistré");
    }

    // afficher l'historique d'un vehicule
    public void historique(int vehiculeId) {
        List<Entretien> liste = entretienService.historique(vehiculeId);

        if (liste.isEmpty()) {
            System.out.println("Aucun entretien pour ce vehicule");
            return;
        }

        for (Entretien e : liste) {
            System.out.println(e.getDateEntretien() + " - " + e.getKm() + " km - "
                    + e.getPrix() + " DH - " + e.getGarage());
        }
    }
}
