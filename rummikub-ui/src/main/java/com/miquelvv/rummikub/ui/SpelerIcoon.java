package com.miquelvv.rummikub.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;  

public class SpelerIcoon extends VBox {
	
	private String name;
	
	public SpelerIcoon(String name) {
		this.name = name;
		buildIcoon();
		buildGrid();
	}
	
	private void buildGrid() {
		
	}
	
	private void buildIcoon() {
		CornerRadii corners = new CornerRadii(5.5, 5.5, 5.5, 5.5, false);
		this.setBackground(new Background(new BackgroundFill(Color.rgb(33, 33, 33, 0.3), corners, Insets.EMPTY)));
		this.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, corners, BorderWidths.DEFAULT)));
		this.setPrefWidth(120);
		this.setMaxWidth(135);
		
		Label nameLbl = new Label();
		nameLbl.setText(name.toUpperCase());
		nameLbl.setTextFill(Color.WHITE);
		nameLbl.setFont(Font.font ("Verdana", 16));
		this.setAlignment(Pos.CENTER);
		this.getChildren().add(nameLbl);
	}
	
}
