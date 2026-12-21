package com.autosuivie.dao;

import com.autosuivie.models.Vehicule;
import java.util.List;

public interface VehiculeDAO {

    void ajouter(Vehicule vehicule);

    List<Vehicule> afficherTous();

    Vehicule chercherParId(int id);

    void modifier(Vehicule vehicule);

    void supprimer(int id);
}
