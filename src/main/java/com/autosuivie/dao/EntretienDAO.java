package com.autosuivie.dao;

import com.autosuivie.models.Entretien;
import java.util.List;

public interface EntretienDAO {
    void ajouter(Entretien entretien);

    List<Entretien> afficherTous();

    Entretien chercherParId(int id);

    void modifier(Entretien entretien);

    void supprimer(int id);
}
