package com.miquelvv.rummikub.ui;

import com.miquelvv.rummikub.service.GameController;
import com.miquelvv.rummikub.exceptions.*;

import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class InlogPaneel extends StartPaneel {
    private final StartScreen parent;
    private TextField txfGebruikersnaam;
    private Label inlogMelding;
    private Label lblHelptekst;

    public InlogPaneel(StartScreen parent, GameController dc) {
        super(dc);
        this.parent = parent;
        buildGui();
    }

    protected void buildGui() {
        setAlignment(Pos.CENTER);
        setHgap(10);
        setVgap(10);

        Label lblGebruikersnaam = new Label(i18n.vertaler("naamSpeler"));

        txfGebruikersnaam = new TextField();

        Button btnLogin = new Button("Login");

        inlogMelding = new Label();

        btnLogin.setOnAction(this::actLogin);

        this.add(lblGebruikersnaam, 0, 0);
        this.add(txfGebruikersnaam, 1, 0);
        this.add(btnLogin, 0, 2);
        this.add(inlogMelding, 0, 4);
    }

    private void actLogin(ActionEvent event) {
        try {
            dc.logOn(txfGebruikersnaam.getText());
            inlogMelding.setText(String.format("%s %s", txfGebruikersnaam.getText(), i18n.vertaler("LoginGeslaagd")));
            if (lblHelptekst != null)
                lblHelptekst.setText("");
            txfGebruikersnaam.setText("");
        } catch (AlreadyAddedException ex) {
            if (lblHelptekst != null)
                lblHelptekst.setText("");

            lblHelptekst = new Label(ex.getMessage());
            lblHelptekst.setTextFill(Color.RED);
            this.add(lblHelptekst, 0, 3);
        }
        if (dc.gameIsFull()) {
            gaNaarStartmenuPaneel();
        }

    }

    private void gaNaarStartmenuPaneel() {
        StartPaneel paneel = new StartMenuPanel(parent, dc);
        parent.getChildren().remove(parent.getPaneel());
        parent.setPaneel(paneel);
    }
}
