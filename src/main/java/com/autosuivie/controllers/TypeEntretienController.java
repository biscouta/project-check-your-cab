package com.autosuivie.controllers;

import com.autosuivie.models.TypeEntretien;
import com.autosuivie.services.TypeEntretienService;

import java.util.List;

public class TypeEntretienController {

    private TypeEntretienService typeService;

    public TypeEntretienController(TypeEntretienService typeService) {
        this.typeService = typeService;
    }

    // ajouter un type d'entretien
    public void ajouter(TypeEntretien type) {
        if (type.getNom() == null || type.getNom().isEmpty()) {
            System.out.println("Le nom est obligatoire !");
            return;
        }
        typeService.ajouter(type);
        System.out.println("Type ajouté");
    }

    // afficher tous les types
    public void afficherTous() {
        List<TypeEntretien> liste = typeService.afficherTous();

        if (liste.isEmpty()) {
            System.out.println("Aucun type d'entretien");
            return;
        }

        for (TypeEntretien t : liste) {
            System.out.println(t.getId() + " - " + t.getNom() + " - chaque "
                    + t.getFrequenceKm() + " km ou " + t.getFrequenceMois() + " mois");
        }
    }

    // modifier un type
    public void modifier(TypeEntretien type) {
        typeService.modifier(type);
        System.out.println("Type modifié");
    }

    // supprimer un type
    public void supprimer(int typeId) {
        typeService.supprimer(typeId);
        System.out.println("Type supprimé");
    }
}
