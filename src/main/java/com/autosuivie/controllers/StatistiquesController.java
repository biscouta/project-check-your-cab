package com.autosuivie.controllers;

import com.autosuivie.models.Alerte;
import com.autosuivie.models.TypeEntretien;
import com.autosuivie.services.EntretienService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class StatistiquesController {

    private EntretienService entretienService;

    public StatistiquesController(EntretienService entretienService) {
        this.entretienService = entretienService;
    }

    // afficher les alertes
    public void afficherAlertes() {
        List<Alerte> alertes = entretienService.calculerAlertes();

        if (alertes.isEmpty()) {
            System.out.println("Aucune alerte");
            return;
        }

        for (Alerte a : alertes) {
            System.out.println(a.getStatut() + " : " + a.getMessage());
        }
    }

    // total depensé pour un vehicule dans une année
    public void afficherTotalDepense(int vehiculeId, int annee) {

        BigDecimal total = entretienService.totalDepense(vehiculeId, annee);

        System.out.println("Total dépensé en " + annee + " : " + total + " DH");

    }

    // le type d'entretien le plus cher
    public void afficherTypeLePlusCouteux() {
        Optional<TypeEntretien> type = entretienService.typeLePlusCouteux();

        if (type.isPresent()) {
            System.out.println("Type le plus coûteux : " + type.get().getNom());
        } else {
            System.out.println("Pas encore de données");
        }
    }
}