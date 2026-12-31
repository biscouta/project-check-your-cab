package com.autosuivie.services.impl;

import com.autosuivie.dao.VehiculeDAO;
import com.autosuivie.dao.impl.VehiculeDAOImpl;
import com.autosuivie.exception.BusinessException;
import com.autosuivie.models.Vehicule;
import com.autosuivie.services.VehiculeService;

import java.util.List;

public class VehiculeServiceImpl implements VehiculeService {

    private VehiculeDAO vehiculeDAO;

    public VehiculeServiceImpl() {
        vehiculeDAO = new VehiculeDAOImpl();
    }

    @Override
    public void ajouter(Vehicule vehicule) {

        if (vehicule == null) {
            throw new IllegalArgumentException("Vehicule invalide");
        }

        if (vehicule.getMarque() == null ||
                vehicule.getMarque().trim().isEmpty()) {
            throw new IllegalArgumentException("La marque est obligatoire");
        }

        if (vehicule.getImmatriculation() == null ||
                vehicule.getImmatriculation().trim().isEmpty()) {
            throw new IllegalArgumentException("Immatriculation obligatoire");
        }

        if (vehicule.getKmActuel() < vehicule.getKmInitial()) {
            throw new IllegalArgumentException("Kilometrage invalide");
        }

        vehiculeDAO.ajouter(vehicule);
    }

    @Override
    public List<Vehicule> afficherTous() {
        return vehiculeDAO.afficherTous();
    }

    @Override
    public Vehicule chercherParId(int id) {
        return vehiculeDAO.chercherParId(id);
    }

    @Override
    public void modifier(Vehicule vehicule) {

        if (vehicule == null) {
            throw new IllegalArgumentException("Vehicule invalide");
        }

        Vehicule ancien = vehiculeDAO.chercherParId(vehicule.getId());

        if (ancien == null) {
            throw new IllegalArgumentException("Vehicule introuvable");
        }

        if (vehicule.getKmActuel() < ancien.getKmActuel()) {
            throw new IllegalArgumentException(
                    "Le kilometrage ne peut pas diminuer");
        }

        vehiculeDAO.modifier(vehicule);
    }

    @Override
    public void mettreAjourKilometrage(int idVehicule, int nouveauKm) {
        Vehicule vehicule = vehiculeDAO.chercherParId(idVehicule);
        if (vehicule == null) {
            throw new BusinessException("Véhicule introuvable.");
        }
        if (nouveauKm < vehicule.getKmActuel()) {
            throw new BusinessException("Le kilométrage ne peut pas diminuer.");
        }
        vehicule.setKmActuel(nouveauKm);
        vehiculeDAO.modifier(vehicule);
    }

    @Override
    public void supprimer(int id) {
        vehiculeDAO.supprimer(id);
    }
}