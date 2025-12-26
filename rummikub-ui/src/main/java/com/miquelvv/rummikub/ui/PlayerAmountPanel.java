package com.miquelvv.rummikub.ui;

import com.miquelvv.rummikub.service.GameController;
import com.miquelvv.rummikub.exceptions.IncorrectPlayerAmountException;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class PlayerAmountPanel extends StartPaneel {
	
	private final StartScreen parent;
	
	private TextField txfAantalSpelers;
	private boolean defaultValueInAantalSpelers;
	Label lblHelptekst;
	
	public PlayerAmountPanel(StartScreen parent, GameController dc) {
		super(dc);
		this.parent = parent;
		defaultValueInAantalSpelers=true;
		buildGui();
	}
	
	protected void buildGui() {
		
        setAlignment(Pos.CENTER);
        setHgap(10);
        
        EventHandler<Event> clearText = new EventHandler<Event>() { 
        	@Override 
        	public void handle(Event e) { 
        		if(defaultValueInAantalSpelers) {
        			txfAantalSpelers.setText("");
        			defaultValueInAantalSpelers=false;
        		}
        	} 
        };
        
		txfAantalSpelers = new TextField(i18n.vertaler("aantalSpelersAanmelden"));
		txfAantalSpelers.setOnMouseClicked(clearText);
		txfAantalSpelers.setOnKeyPressed(clearText);
		
		Button btnStartSpel = new Button("Begin");
		btnStartSpel.setOnAction(this::actSetAantalSpelers);
		
		//this.getChildren().addAll(aantalSpelers, btnStartSpel);
		this.add(txfAantalSpelers, 0, 0);
		this.add(btnStartSpel, 1, 0);
	}
	
	private void actSetAantalSpelers(ActionEvent event) {
		try {
			dc.startGame(Integer.parseInt(txfAantalSpelers.getText().trim()));
			goToLogInScreen();
		} catch (NumberFormatException nfe) {
			if (lblHelptekst != null)
				lblHelptekst.setText("");
			
			lblHelptekst = new Label(i18n.vertaler("aantalSpelersError"));
			lblHelptekst.setTextFill(Color.RED);
			this.add(lblHelptekst, 0, 1);
			
		} catch (IncorrectPlayerAmountException ex) {
			if (lblHelptekst != null)
				lblHelptekst.setText("");
			
			lblHelptekst = new Label(ex.getMessage());
			lblHelptekst.setTextFill(Color.RED);
			this.add(lblHelptekst, 0, 1);
		}
	}
	
	private void goToLogInScreen() {		
		StartPaneel paneel = new InlogPaneel(parent, dc);
		parent.getChildren().remove(parent.getPaneel());
		parent.setPaneel(paneel);

	}

}
