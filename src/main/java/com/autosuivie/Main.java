package com.autosuivie;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Locale;

public class Main extends Application {
    public static void main(String[] args) {
        Locale.setDefault(Locale.FRENCH);
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        Scene scene = new Scene(FXMLLoader.load(Main.class.getResource("/autosuivi.fxml")), 920, 600);
        stage.setTitle("AutoSuivi — Entretien des véhicules");
        stage.setMinWidth(720);
        stage.setMinHeight(440);
        stage.setScene(scene);
        stage.show();
    }
}
