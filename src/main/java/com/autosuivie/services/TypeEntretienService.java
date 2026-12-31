package com.autosuivie.services;

import com.autosuivie.models.TypeEntretien;
import java.util.List;

public interface TypeEntretienService {
    void ajouter(TypeEntretien type);
    List<TypeEntretien> afficherTous();

    TypeEntretien chercherParId(int id);

    void modifier(TypeEntretien type);
    void supprimer(int typeId);
}
