package com.miquelvv.rummikub.ui;

import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Color;

public class PlayerBoardView extends TilePane implements StoneViewContainer{
	public PlayerBoardView() {
		setStyling();
		setDragAndDropEvents();
	}
	
	public void setStyling() {
		this.setBackground(new Background(new BackgroundFill(Color.rgb(222, 184, 135, 0.3), new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY)));
	}
	
	@Override
	public void addStone(StoneView steen, double x, double y) {
		this.getChildren().add(steen);
	}

	@Override
	public void removeStoneView(StoneView steen) {
		this.getChildren().remove(steen);
	}

}
