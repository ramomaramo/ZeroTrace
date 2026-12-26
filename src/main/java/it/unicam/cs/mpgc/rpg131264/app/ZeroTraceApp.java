package it.unicam.cs.mpgc.rpg131264.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Punto di avvio dell'applicazione: crea la finestra principale.
 */
public class ZeroTraceApp extends Application {

    private static final double LARGHEZZA = 800;
    private static final double ALTEZZA = 600;

    @Override
    public void start(Stage finestra) {
        finestra.setTitle("ZeroTrace");
        finestra.setScene(new Scene(new StackPane(new Label("ZeroTrace")), LARGHEZZA, ALTEZZA));
        finestra.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}