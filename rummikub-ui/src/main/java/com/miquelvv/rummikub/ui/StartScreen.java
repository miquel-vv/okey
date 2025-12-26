package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;

import com.miquelvv.rummikub.service.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class StartScreen extends VBox {
	
	
	private StartPaneel paneel;
	Image img;
	ImageView logo = new ImageView(img);
	
	public StartScreen(GameController dc) throws URISyntaxException {
		img = new Image(getClass().getResource("/rummikub-logo.png").toURI().toString());
		buildGui(dc);
	}
	
	public void setPaneel(StartPaneel sp) {
		this.paneel = sp;
		this.getChildren().add(this.paneel);
	}
	
	public StartPaneel getPaneel() {
		return paneel;
	}
	
	private void buildGui(GameController dc) throws URISyntaxException {
		setAlignment(Pos.CENTER);
        setPadding(new Insets(20));	
		paneel = new LanguageMenuPanel(this, dc);
		
		this.getChildren().addAll(logo, paneel);	
	}
}
