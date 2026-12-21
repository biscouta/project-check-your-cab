package com.autosuivie.services;

import com.autosuivie.models.Alerte;
import com.autosuivie.models.Entretien;
import com.autosuivie.models.TypeEntretien;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface EntretienService {
    void enregistrer(Entretien entretien);
    List<Entretien> historique(int vehiculeId);
    List<Alerte> calculerAlertes();
    BigDecimal totalDepense(int vehiculeId, int annee);
    Optional<TypeEntretien> typeLePlusCouteux();
}
