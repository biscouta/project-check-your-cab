package com.autosuivie.services;

import com.autosuivie.models.Vehicule;
import java.util.List;

public interface VehiculeService {
    void ajouter(Vehicule vehicule);
    List<Vehicule> afficherTous();
    void modifier(Vehicule vehicule);
    void mettreAjourKilometrage(int idVehicule,int nouveaukm);
    void supprimer(int VehiculeId);
}
