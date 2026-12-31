package com.autosuivie.services.impl;

import com.autosuivie.dao.TypeEntretienDAO;
import com.autosuivie.dao.EntretienDAO;
import com.autosuivie.dao.impl.TypeEntretienDAOImpl;
import com.autosuivie.dao.impl.EntretienDAOImpl;

import com.autosuivie.models.TypeEntretien;
import com.autosuivie.models.Entretien;
import com.autosuivie.services.TypeEntretienService;

import java.util.List;

public class TypeEntretienServiceImpl implements TypeEntretienService {

    private TypeEntretienDAO typeDAO;
    private EntretienDAO entretienDAO;

    public TypeEntretienServiceImpl() {
        typeDAO = new TypeEntretienDAOImpl();
        entretienDAO = new EntretienDAOImpl();
    }

    @Override
    public void ajouter(TypeEntretien type) {

        if (type == null) {
            throw new IllegalArgumentException("Type invalide");
        }

        if (type.getNom() == null || type.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if (type.getFrequenceKm() <= 0 &&
                type.getFrequenceMois() <= 0) {
            throw new IllegalArgumentException(
                    "Une frequence doit etre positive");
        }

        typeDAO.ajouter(type);
    }

    @Override
    public List<TypeEntretien> afficherTous() {
        return typeDAO.afficherTous();
    }

    @Override
    public TypeEntretien chercherParId(int id) {
        return typeDAO.chercherParId(id);
    }

    @Override
    public void modifier(TypeEntretien type) {

        if (type == null) {
            throw new IllegalArgumentException("Type invalide");
        }

        if (type.getFrequenceKm() <= 0 &&
                type.getFrequenceMois() <= 0) {
            throw new IllegalArgumentException("Frequence invalide");
        }

        typeDAO.modifier(type);
    }

    @Override
    public void supprimer(int id) {

        List<Entretien> entretiens = entretienDAO.afficherTous();

        for (Entretien entretien : entretiens) {

            if (entretien.getTypeId() == id) {
                throw new IllegalArgumentException(
                        "Impossible de supprimer un type utilise");
            }
        }

        typeDAO.supprimer(id);
    }
}