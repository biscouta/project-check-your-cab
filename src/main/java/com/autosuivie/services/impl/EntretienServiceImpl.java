package com.autosuivie.services.impl;

import com.autosuivie.dao.EntretienDAO;
import com.autosuivie.dao.VehiculeDAO;
import com.autosuivie.dao.TypeEntretienDAO;

import com.autosuivie.dao.impl.EntretienDAOImpl;
import com.autosuivie.dao.impl.VehiculeDAOImpl;
import com.autosuivie.dao.impl.TypeEntretienDAOImpl;

import com.autosuivie.models.Entretien;
import com.autosuivie.models.Vehicule;
import com.autosuivie.models.TypeEntretien;
import com.autosuivie.models.Alerte;
import com.autosuivie.models.StatutAlerte;

import com.autosuivie.services.EntretienService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class EntretienServiceImpl implements EntretienService {

    private EntretienDAO entretienDAO;
    private VehiculeDAO vehiculeDAO;
    private TypeEntretienDAO typeDAO;

    public EntretienServiceImpl() {

        entretienDAO = new EntretienDAOImpl();
        vehiculeDAO = new VehiculeDAOImpl();
        typeDAO = new TypeEntretienDAOImpl();
    }

    @Override
    public void ajouter(Entretien entretien) {

        if (entretien == null) {
            throw new IllegalArgumentException("Entretien invalide");
        }

        if (entretien.getDateEntretien() == null ||
                entretien.getDateEntretien().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date invalide");
        }

        if (entretien.getPrix() < 0) {
            throw new IllegalArgumentException("Prix invalide");
        }

        Vehicule vehicule =
                vehiculeDAO.chercherParId(entretien.getVehiculeId());

        if (vehicule == null) {
            throw new IllegalArgumentException("Vehicule introuvable");
        }

        if (entretien.getKm() > vehicule.getKmActuel()) {
            throw new IllegalArgumentException(
                    "Kilometrage entretien superieur au kilometrage actuel");
        }

        entretienDAO.ajouter(entretien);
    }

    @Override
    public List<Entretien> afficherTous() {

        return entretienDAO.afficherTous();
    }

    @Override
    public Entretien chercherParId(int id) {

        return entretienDAO.chercherParId(id);
    }

    @Override
    public void modifier(Entretien entretien) {

        if (entretien == null || entretien.getPrix() < 0) {
            throw new IllegalArgumentException("Entretien invalide");
        }

        if (entretien.getDateEntretien() == null ||
                entretien.getDateEntretien().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date invalide");
        }

        entretienDAO.modifier(entretien);
    }

    @Override
    public void supprimer(int id) {

        entretienDAO.supprimer(id);
    }

    @Override
    public List<Alerte> calculerAlertes(int vehiculeId) {

        List<Alerte> alertes = new ArrayList<>();

        Vehicule vehicule = vehiculeDAO.chercherParId(vehiculeId);

        if (vehicule == null) {
            return alertes;
        }

        List<TypeEntretien> types = typeDAO.afficherTous();

        List<Entretien> entretiens = entretienDAO.afficherTous();

        for (TypeEntretien type : types) {

            Entretien dernier = null;

            for (Entretien entretien : entretiens) {

                if (entretien.getVehiculeId() == vehiculeId &&
                        entretien.getTypeId() == type.getId()) {

                    if (dernier == null ||
                            entretien.getDateEntretien().isAfter(
                                    dernier.getDateEntretien())) {
                        dernier = entretien;
                    }
                }
            }

            LocalDate dateReference;
            int kmReference;

            if (dernier == null) {
                dateReference = vehicule.getDateAjout();
                kmReference = vehicule.getKmInitial();
            } else {
                dateReference = dernier.getDateEntretien();
                kmReference = dernier.getKm();
            }

            int prochainKm = 0;
            LocalDate prochaineDate = null;

            if (type.getFrequenceKm() > 0) {
                prochainKm = kmReference + type.getFrequenceKm();
            }

            if (type.getFrequenceMois() > 0) {
                prochaineDate = dateReference.plusMonths(
                        type.getFrequenceMois());
            }

            boolean enRetardKm =
                    prochainKm > 0 &&
                            vehicule.getKmActuel() >= prochainKm;

            boolean enRetardDate =
                    prochaineDate != null &&
                            !LocalDate.now().isBefore(prochaineDate);

            boolean bientotKm =
                    prochainKm > 0 &&
                            prochainKm - vehicule.getKmActuel() < 1000 &&
                            !enRetardKm;

            boolean bientotDate =
                    prochaineDate != null &&
                            !enRetardDate &&
                            !LocalDate.now().isBefore(
                                    prochaineDate.minusDays(30));

            StatutAlerte statut;

            if (enRetardKm || enRetardDate) {
                statut = StatutAlerte.EN_RETARD;
            } else if (bientotKm || bientotDate) {
                statut = StatutAlerte.BIENTOT;
            } else {
                statut = StatutAlerte.A_JOUR;
            }

            Alerte alerte = new Alerte(
                    "Entretien : " + type.getNom(),
                    prochainKm,
                    prochaineDate,
                    statut,
                    vehiculeId,
                    type.getId()
            );

            alertes.add(alerte);
        }

        return alertes;
    }

    @Override
    public void enregistrer(Entretien entretien) {
        ajouter(entretien);
    }

    @Override
    public List<Entretien> historique(int vehiculeId) {
        return entretienDAO.afficherTous().stream()
                .filter(entretien -> entretien.getVehiculeId() == vehiculeId)
                .sorted(Comparator.comparing(Entretien::getDateEntretien)
                        .thenComparingInt(Entretien::getId).reversed())
                .toList();
    }

    @Override
    public List<Alerte> calculerAlertes() {
        List<Alerte> alertes = new ArrayList<>();
        for (Vehicule vehicule : vehiculeDAO.afficherTous()) {
            alertes.addAll(calculerAlertes(vehicule.getId()));
        }
        return alertes;
    }

    @Override
    public BigDecimal totalDepense(int vehiculeId, int annee) {
        return entretienDAO.afficherTous().stream()
                .filter(entretien -> entretien.getVehiculeId() == vehiculeId)
                .filter(entretien -> entretien.getDateEntretien().getYear() == annee)
                .map(entretien -> BigDecimal.valueOf(entretien.getPrix()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public Optional<TypeEntretien> typeLePlusCouteux() {
        Map<Integer, BigDecimal> totaux = new HashMap<>();
        for (Entretien entretien : entretienDAO.afficherTous()) {
            totaux.merge(entretien.getTypeId(), BigDecimal.valueOf(entretien.getPrix()), BigDecimal::add);
        }

        return typeDAO.afficherTous().stream()
                .filter(type -> totaux.containsKey(type.getId()))
                .sorted(Comparator.comparing((TypeEntretien type) -> totaux.get(type.getId()))
                        .reversed().thenComparingInt(TypeEntretien::getId))
                .findFirst();
    }
}