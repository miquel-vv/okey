package com.miquelvv.rummikub.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.effect.InnerShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ActieButton extends Button {
	
	public ActieButton(String label, EventHandler<ActionEvent> eventHandler) {
		this.setText(label);
		this.setWrapText(true);
		this.setTextAlignment(TextAlignment.CENTER);
		this.setFont(Font.font("Verdana", 16));
		this.setTextFill(Color.WHITE);
		this.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		this.setBackground(new Background(new BackgroundFill(Color.GREEN, new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY)));
		this.setOnMouseEntered(e -> this.setBackground(new Background(new BackgroundFill(Color.DARKGREEN, new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY))));
		this.setOnMouseExited(e -> this.setBackground(new Background(new BackgroundFill(Color.GREEN, new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY))));
		this.setOnMousePressed(e -> this.setEffect(new InnerShadow(20, Color.BLACK)));
		this.setOnMouseReleased(e -> this.setEffect(new InnerShadow(0, Color.BLACK)));
		this.setOnAction(eventHandler);
	}

}
