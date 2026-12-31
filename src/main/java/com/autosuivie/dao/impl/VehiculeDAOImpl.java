package com.autosuivie.dao.impl;

import com.autosuivie.dao.VehiculeDAO;
import com.autosuivie.models.Vehicule;
import com.autosuivie.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculeDAOImpl implements VehiculeDAO {

    @Override
    public void ajouter(Vehicule v) {

        String sql = "INSERT INTO vehicule " +
                "(marque, modele, immatriculation, annee, km_actuel, km_initial, date_ajout) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getMarque());
            ps.setString(2, v.getModele());
            ps.setString(3, v.getImmatriculation());
            ps.setInt(4, v.getAnnee());
            ps.setInt(5, v.getKmActuel());
            ps.setInt(6, v.getKmInitial());
            ps.setDate(7, Date.valueOf(v.getDateAjout()));

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }
    }

    @Override
    public List<Vehicule> afficherTous() {

        List<Vehicule> liste = new ArrayList<>();
        String sql = "SELECT * FROM vehicule";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Vehicule v = new Vehicule();

                v.setId(rs.getInt("id"));
                v.setMarque(rs.getString("marque"));
                v.setModele(rs.getString("modele"));
                v.setImmatriculation(rs.getString("immatriculation"));
                v.setAnnee(rs.getInt("annee"));
                v.setKmActuel(rs.getInt("km_actuel"));
                v.setKmInitial(rs.getInt("km_initial"));
                v.setDateAjout(rs.getDate("date_ajout").toLocalDate());

                liste.add(v);
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }

        return liste;
    }

    @Override
    public Vehicule chercherParId(int id) {
        String sql = "SELECT * FROM vehicule WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Vehicule v = new Vehicule();

                    v.setId(rs.getInt("id"));
                    v.setMarque(rs.getString("marque"));
                    v.setModele(rs.getString("modele"));
                    v.setImmatriculation(rs.getString("immatriculation"));
                    v.setAnnee(rs.getInt("annee"));
                    v.setKmActuel(rs.getInt("km_actuel"));
                    v.setKmInitial(rs.getInt("km_initial"));
                    v.setDateAjout(rs.getDate("date_ajout").toLocalDate());

                    return v;
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }

        return null;
    }

    @Override
    public void modifier(Vehicule v) {
        String sql = "UPDATE vehicule SET marque=?, modele=?, immatriculation=?, " +
                "annee=?, km_actuel=?, km_initial=?, date_ajout=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getMarque());
            ps.setString(2, v.getModele());
            ps.setString(3, v.getImmatriculation());
            ps.setInt(4, v.getAnnee());
            ps.setInt(5, v.getKmActuel());
            ps.setInt(6, v.getKmInitial());
            ps.setDate(7, Date.valueOf(v.getDateAjout()));
            ps.setInt(8, v.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM vehicule WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new IllegalStateException("Opération impossible en base de données.", e);
        }
    }
}
