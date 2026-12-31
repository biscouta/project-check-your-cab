package com.autosuivie;

import com.autosuivie.models.*;
import com.autosuivie.services.impl.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;
import java.util.function.IntConsumer;

public class AutoSuivi {
    private final VehiculeServiceImpl vehicles = new VehiculeServiceImpl();
    private final TypeEntretienServiceImpl types = new TypeEntretienServiceImpl();
    private final EntretienServiceImpl maintenance = new EntretienServiceImpl();
    private final DateTimeFormatter dates = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    @FXML private TextField brand, model, plate, year, km, name, intervalKm, months, serviceKm, price, garage;
    @FXML private ComboBox<Choice> car, kind;
    @FXML private DatePicker date;
    @FXML private Label status;
    @FXML private ListView<Row> fleet, catalog, history, alerts;

    private record Row(int id, String description) {
        public String toString() { return description; }
    }
    private record Choice(int id, String label) {
        public String toString() { return label; }
    }

    @FXML private void initialize() {
        date.setValue(LocalDate.now());
        reload();
    }

    private void select(ComboBox<Choice> box, Choice previous) {
        if (box.getItems().contains(previous)) box.setValue(previous);
        else box.getSelectionModel().selectFirst();
    }

    private int selectedId(ListView<Row> table) {
        Row selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) throw new IllegalArgumentException("Sélectionnez une ligne du tableau.");
        return selected.id();
    }

    private void runAction(Runnable action) {
        try {
            action.run();
        } catch (RuntimeException e) {
            String message = e.getMessage();
            if (e.getCause() instanceof SQLException sql &&
                    ("23505".equals(sql.getSQLState()) || sql.getErrorCode() == 1062))
                message = "Cette immatriculation ou ce type existe déjà.";
            new Alert(Alert.AlertType.ERROR, message).showAndWait();
        }
    }

    private void saved(String message) {
        refresh();
        status.setText(message);
    }

    @FXML private void reload() { runAction(this::refresh); }

    private void delete(ListView<Row> table, String message, IntConsumer remove) {
        runAction(() -> {
            int id = selectedId(table);
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                remove.accept(id);
                refresh();
            }
        });
    }

    @FXML private void deleteVehicle() { delete(fleet, "Supprimer ce véhicule et tout son historique ?", vehicles::supprimer); }
    @FXML private void deleteType() { delete(catalog, "Supprimer ce type ?", types::supprimer); }
    @FXML private void deleteEntry() { delete(history, "Supprimer cet entretien ?", maintenance::supprimer); }

    private static int number(String value, String label) {
        try {
            int n = Integer.parseInt(value.strip());
            if (n >= 0) return n;
        } catch (NumberFormatException ignored) {}
        throw new IllegalArgumentException(label + " doit être un entier positif ou nul.");
    }

    @FXML private void addVehicle() {
        runAction(() -> {
            int mileage = number(km.getText(), "Le kilométrage");
            int y = number(year.getText(), "L’année");
            if (y < 1886 || y > LocalDate.now().getYear() + 1)
                throw new IllegalArgumentException("Vérifiez l’année du véhicule.");
            if (model.getText().isBlank()) throw new IllegalArgumentException("Indiquez le modèle.");
            vehicles.ajouter(new Vehicule(brand.getText().strip(), model.getText().strip(),
                    plate.getText().strip().toUpperCase(java.util.Locale.ROOT), y, mileage, mileage, LocalDate.now()));
            for (var field : new TextField[]{brand, model, plate, year, km}) field.setText("");
            saved("Véhicule ajouté.");
        });
    }

    @FXML private void addType() {
        runAction(() -> {
            types.ajouter(new TypeEntretien(name.getText().strip(), number(intervalKm.getText(), "L’intervalle"),
                            number(months.getText(), "L’intervalle")));
            name.setText("");
            saved("Type d’entretien ajouté.");
        });
    }

    @FXML private void addEntry() {
        runAction(() -> {
            if (car.getValue() == null || kind.getValue() == null)
                throw new IllegalArgumentException("Ajoutez d’abord un véhicule et un type d’entretien.");
            LocalDate day = date.getValue();
            String amount = price.getText().strip().replace(',', '.');
            if (!amount.matches("[0-9]{1,8}([.][0-9]{1,2})?"))
                throw new IllegalArgumentException("Prix invalide. Exemple valide 125,50.");
            maintenance.enregistrer(new Entretien(day, number(serviceKm.getText(), "Le kilométrage"),
                    Double.parseDouble(amount), garage.getText().strip(),
                    car.getValue().id(), kind.getValue().id()));
            serviceKm.setText("");
            price.setText("");
            garage.setText("");
            saved("Entretien enregistré.");
        });
    }

    @FXML private void updateKm() {
        runAction(() -> {
            int id = selectedId(fleet);
            TextInputDialog dialog = new TextInputDialog(String.valueOf(vehicles.chercherParId(id).getKmActuel()));
            dialog.setHeaderText("Nouveau kilométrage");
            dialog.showAndWait().ifPresent(value -> {
                vehicles.mettreAjourKilometrage(id, number(value, "Le kilométrage"));
                saved("Kilométrage mis à jour.");
            });
        });
    }

    private void refresh() {
        var cars = vehicles.afficherTous();
        var categories = types.afficherTous();
        var entries = maintenance.afficherTous();
        var deadlines = maintenance.calculerAlertes();
        var plates = new java.util.HashMap<Integer, String>();
        var names = new java.util.HashMap<Integer, String>();
        Choice previousCar = car.getValue(), previousKind = kind.getValue();
        car.getItems().clear();
        kind.getItems().clear();
        for (var list : java.util.List.of(fleet, catalog, history, alerts)) list.getItems().clear();
        for (Vehicule v : cars) {
            plates.put(v.getId(), v.getImmatriculation());
            car.getItems().add(new Choice(v.getId(), v.getImmatriculation() + " · " + v.getModele()));
            fleet.getItems().add(new Row(v.getId(), "%s %s · %s · %d · %d km · Ajouté le %s".formatted(
                    v.getMarque(), v.getModele(), v.getImmatriculation(), v.getAnnee(), v.getKmActuel(), dates.format(v.getDateAjout()))));
        }
        for (TypeEntretien t : categories) {
            names.put(t.getId(), t.getNom());
            kind.getItems().add(new Choice(t.getId(), t.getNom()));
            var intervals = new java.util.ArrayList<String>();
            if (t.getFrequenceKm() > 0) intervals.add(t.getFrequenceKm() + " km");
            if (t.getFrequenceMois() > 0) intervals.add(t.getFrequenceMois() + " mois");
            catalog.getItems().add(new Row(t.getId(), t.getNom() + " · " + String.join(" ou ", intervals)));
        }
        select(car, previousCar);
        select(kind, previousKind);
        for (Entretien e : entries) {
            String description = String.format(java.util.Locale.FRANCE, "%s · %s · %s · %d km · Prix %.2f",
                    dates.format(e.getDateEntretien()), plates.get(e.getVehiculeId()), names.get(e.getTypeId()), e.getKm(), e.getPrix());
            if (e.getGarage() != null && !e.getGarage().isBlank()) description += " · " + e.getGarage();
            history.getItems().add(new Row(e.getId(), description));
        }
        for (Alerte a : deadlines) {
            String state = switch (a.getStatut()) {
                case EN_RETARD -> "En retard";
                case BIENTOT -> "Bientôt";
                case A_JOUR -> "À jour";
            };
            String description = state + " · " + plates.get(a.getVehiculeId()) + " · " + names.get(a.getTypeId());
            if (a.getProchainKm() > 0) description += " · " + a.getProchainKm() + " km";
            if (a.getProchaineDate() != null) description += " · " + dates.format(a.getProchaineDate());
            alerts.getItems().add(new Row(a.getId(), description));
        }
        String storage = Main.class.getResource("/db.properties") == null ? "Base locale" : "Base configurée";
        status.setText(storage + "    •    " + (cars.isEmpty() ? "Ajoutez votre premier véhicule."
                : categories.isEmpty() ? "Ajoutez un type d’entretien, par exemple Vidange."
                : "Véhicules (" + cars.size() + ")    •    Entretiens (" + entries.size() + ")"));
    }
}


