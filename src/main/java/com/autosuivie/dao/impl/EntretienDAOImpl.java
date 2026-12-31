package com.autosuivie.dao.impl;

import com.autosuivie.dao.EntretienDAO;
import com.autosuivie.models.Entretien;
import com.autosuivie.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntretienDAOImpl implements EntretienDAO {

    @Override
    public void ajouter(Entretien e) {
        String sql = "INSERT INTO entretien " +
                "(date_entretien, km, prix, garage, vehicule_id, type_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(e.getDateEntretien()));
            ps.setInt(2, e.getKm());
            ps.setDouble(3, e.getPrix());
            ps.setString(4, e.getGarage());
            ps.setInt(5, e.getVehiculeId());
            ps.setInt(6, e.getTypeId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new IllegalStateException("Opération impossible en base de données.", ex);
        }
    }

    @Override
    public List<Entretien> afficherTous() {
        List<Entretien> liste = new ArrayList<>();
        String sql = "SELECT * FROM entretien ORDER BY date_entretien DESC";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Entretien e = new Entretien();

                e.setId(rs.getInt("id"));
                e.setDateEntretien(rs.getDate("date_entretien").toLocalDate());
                e.setKm(rs.getInt("km"));
                e.setPrix(rs.getDouble("prix"));
                e.setGarage(rs.getString("garage"));
                e.setVehiculeId(rs.getInt("vehicule_id"));
                e.setTypeId(rs.getInt("type_id"));

                liste.add(e);
            }

        } catch (SQLException ex) {
            throw new IllegalStateException("Opération impossible en base de données.", ex);
        }

        return liste;
    }

    @Override
    public Entretien chercherParId(int id) {
        String sql = "SELECT * FROM entretien WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Entretien e = new Entretien();

                    e.setId(rs.getInt("id"));
                    e.setDateEntretien(rs.getDate("date_entretien").toLocalDate());
                    e.setKm(rs.getInt("km"));
                    e.setPrix(rs.getDouble("prix"));
                    e.setGarage(rs.getString("garage"));
                    e.setVehiculeId(rs.getInt("vehicule_id"));
                    e.setTypeId(rs.getInt("type_id"));

                    return e;
                }
            }

        } catch (SQLException ex) {
            throw new IllegalStateException("Opération impossible en base de données.", ex);
        }

        return null;
    }

    @Override
    public void modifier(Entretien e) {
        String sql = "UPDATE entretien SET date_entretien=?, km=?, prix=?, " +
                "garage=?, vehicule_id=?, type_id=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(e.getDateEntretien()));
            ps.setInt(2, e.getKm());
            ps.setDouble(3, e.getPrix());
            ps.setString(4, e.getGarage());
            ps.setInt(5, e.getVehiculeId());
            ps.setInt(6, e.getTypeId());
            ps.setInt(7, e.getId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new IllegalStateException("Opération impossible en base de données.", ex);
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM entretien WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new IllegalStateException("Opération impossible en base de données.", ex);
        }
    }
}
