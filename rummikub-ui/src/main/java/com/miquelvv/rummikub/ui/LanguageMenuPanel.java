package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;

import com.miquelvv.rummikub.service.GameController;
import com.miquelvv.rummikub.exceptions.WrongLanguage;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import com.miquelvv.rummikub.i18n.I18N;

public class LanguageMenuPanel extends StartPaneel {

	private final StartScreen parent;
	private I18N i18n; 

	
	public LanguageMenuPanel(StartScreen parent, GameController dc) throws URISyntaxException {
		super(dc);
		this.parent = parent;
		i18n = I18N.getInstance();
		buildGui();
	}
	
	@Override
	public void buildGui() throws URISyntaxException {
		
		setAlignment(Pos.CENTER);
		setHgap(10);
		

		ImageView iconDutch = new ImageView(new Image(getClass().getResource("/Dutch.png").toURI().toString(), 50, 50, true, true));
		ImageView iconEnglish = new ImageView(new Image(getClass().getResource("/English.png").toURI().toString(), 50, 50, true, true));
				
		Button btnDutch = new Button();
		Button btnEnglish = new Button();
		
		btnDutch.setGraphic(iconDutch);
		btnEnglish.setGraphic(iconEnglish);
		btnDutch.setPrefSize(10, 10);
		
		btnDutch.setOnAction(this::chooseDutch);
		btnEnglish.setOnAction(this::chooseEnglish);
		
		this.add(btnEnglish,  0, 0);
		this.add(btnDutch, 1, 0);
		
	}
	
	private void chooseDutch(ActionEvent event) {
		try {
			setLanguage("nl");
		} catch (WrongLanguage ex) {
			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setTitle("Fout");
			alert.setHeaderText(null);
			alert.setContentText(ex.getMessage());
			alert.showAndWait();
		}
		goToPlayerAmountScreen();
	}
	 public void setLanguage(String taal) throws WrongLanguage {
	    	//UC1
	    	i18n.setResourceBundle(taal);	
	 }
	    	
	private void chooseEnglish(ActionEvent event) {
		try {
			setLanguage("en");
		} catch (WrongLanguage ex) {
			Alert alert = new Alert(Alert.AlertType.ERROR);
			alert.setTitle("Error");
			alert.setHeaderText(null);
			alert.setContentText(ex.getMessage());
			alert.showAndWait();
		}
		goToPlayerAmountScreen();
	}
	
	private void goToPlayerAmountScreen() {
		StartPaneel paneel = new PlayerAmountPanel(parent, dc);
		parent.getChildren().remove(parent.getPaneel());
		parent.setPaneel(paneel);

	}

}
