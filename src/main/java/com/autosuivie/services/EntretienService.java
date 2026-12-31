package com.autosuivie.services;

import com.autosuivie.models.Alerte;
import com.autosuivie.models.Entretien;
import com.autosuivie.models.TypeEntretien;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface EntretienService {
    void ajouter(Entretien entretien);

    List<Entretien> afficherTous();

    Entretien chercherParId(int id);

    void modifier(Entretien entretien);

    void supprimer(int id);

    List<Alerte> calculerAlertes(int vehiculeId);

    void enregistrer(Entretien entretien);
    List<Entretien> historique(int vehiculeId);
    List<Alerte> calculerAlertes();
    BigDecimal totalDepense(int vehiculeId, int annee);
    Optional<TypeEntretien> typeLePlusCouteux();
}
