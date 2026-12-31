package com.autosuivie.dao.impl;

import com.autosuivie.dao.TypeEntretienDAO;
import com.autosuivie.models.TypeEntretien;
import com.autosuivie.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TypeEntretienDAOImpl implements TypeEntretienDAO {

    @Override
    public void ajouter(TypeEntretien t) {
        String sql = "INSERT INTO type_entretien (nom, frequence_km, frequence_mois) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNom());
            ps.setInt(2, t.getFrequenceKm());
            ps.setInt(3, t.getFrequenceMois());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }
    }

    @Override
    public List<TypeEntretien> afficherTous() {
        List<TypeEntretien> liste = new ArrayList<>();
        String sql = "SELECT * FROM type_entretien";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                TypeEntretien t = new TypeEntretien();

                t.setId(rs.getInt("id"));
                t.setNom(rs.getString("nom"));
                t.setFrequenceKm(rs.getInt("frequence_km"));
                t.setFrequenceMois(rs.getInt("frequence_mois"));

                liste.add(t);
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }

        return liste;
    }

    @Override
    public TypeEntretien chercherParId(int id) {
        String sql = "SELECT * FROM type_entretien WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TypeEntretien t = new TypeEntretien();

                    t.setId(rs.getInt("id"));
                    t.setNom(rs.getString("nom"));
                    t.setFrequenceKm(rs.getInt("frequence_km"));
                    t.setFrequenceMois(rs.getInt("frequence_mois"));

                    return t;
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }

        return null;
    }

    @Override
    public void modifier(TypeEntretien t) {
        String sql = "UPDATE type_entretien SET nom=?, frequence_km=?, frequence_mois=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getNom());
            ps.setInt(2, t.getFrequenceKm());
            ps.setInt(3, t.getFrequenceMois());
            ps.setInt(4, t.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM type_entretien WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }
    }
}
