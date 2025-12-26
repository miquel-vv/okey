package com.miquelvv.rummikub.ui;

import com.miquelvv.rummikub.service.GameController;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;

public class StartMenuPanel extends StartPaneel {
	
	private final StartScreen parent;
	
	public StartMenuPanel(StartScreen parent, GameController dc) {
		super(dc);
		this.parent = parent;
		buildGui();
	}
	
	public void buildGui() {
        setAlignment(Pos.CENTER);
        setHgap(10);
        setVgap(10);
        
        String aantalSpelers = String.format("%s%n%s", i18n.vertaler("iedereenAangemeld"), dc.returnPlayers());
		TextArea spelerslijst = new TextArea(aantalSpelers);
		spelerslijst.setEditable(false);
		
        ScrollPane scrollOverzicht = new ScrollPane();
        scrollOverzicht.setContent(spelerslijst);
       // scrollOverzicht.setFitToWidth(true);
        //scrollOverzicht.setFitToHeight(true);
        //scrollOverzicht.setHvalue(100);
        scrollOverzicht.setHbarPolicy(ScrollBarPolicy.NEVER);
        scrollOverzicht.setVbarPolicy(ScrollBarPolicy.NEVER);
        
		
		Button btnSpeelSpel = new Button(i18n.vertaler("speelSpel"));
		btnSpeelSpel.setOnAction(this::gaNaarSpel);
		Button btnGeefOverzicht = new Button(i18n.vertaler("geefOverzicht"));
		
		GridPane.setColumnSpan(scrollOverzicht, 2);
		GridPane.setRowSpan(scrollOverzicht, 4);
		
		this.add(scrollOverzicht, 0, 0);
		this.add(btnSpeelSpel, 0, 4);
		this.add(btnGeefOverzicht, 1, 4);
	}
	
	private void gaNaarSpel(ActionEvent event) {
		SpeelScherm paneel = new SpeelScherm(dc);
		Scene scene = new Scene(paneel, 1400, 800);
        Stage stage = (Stage) this.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
	}
	
}
