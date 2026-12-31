package com.autosuivie.dao;

import com.autosuivie.models.TypeEntretien;
import java.util.List;

public interface TypeEntretienDAO {

    void ajouter(TypeEntretien type);

    List<TypeEntretien> afficherTous();

    TypeEntretien chercherParId(int id);

    void modifier(TypeEntretien type);

    void supprimer(int id);
}
