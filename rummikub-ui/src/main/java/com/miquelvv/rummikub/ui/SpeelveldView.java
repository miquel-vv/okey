package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;
import java.util.List;

import com.miquelvv.rummikub.service.GameController;
import com.miquelvv.rummikub.core.StoneCollection;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.effect.InnerShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;

public class SpeelveldView extends FlowPane{
	
	private GameController dc;
	
	public SpeelveldView(GameController dc) {
		super(Orientation.VERTICAL);
		this.dc = dc;
		this.setVgap(8);
		this.setHgap(8);
		createCollections();
		createNewCollectionButton();
	}
	
	private void createNewCollectionButton() {
		Image img;
		try {
			img = new Image(getClass().getResource("/add.png").toURI().toString());
		} catch (URISyntaxException e) {
			throw new RuntimeException(e);
		}
		
		ImageView view = new ImageView(img);
		view.setFitHeight(50);
	    view.setPreserveRatio(true);
		
		Button btn = new Button(null, view);
		btn.setBackground(new Background(new BackgroundFill(Color.rgb(33, 33, 33, 0.3), new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY)));
		btn.setOnMouseEntered(e -> btn.setBackground(new Background(new BackgroundFill(Color.rgb(33, 33, 33, 0.8), new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY))));
		btn.setOnMouseExited(e -> btn.setBackground(new Background(new BackgroundFill(Color.rgb(33, 33, 33, 0.3), new CornerRadii(5.5, 5.5, 5.5, 5.5, false), Insets.EMPTY))));
		btn.setOnMousePressed(e -> btn.setEffect(new InnerShadow(20, Color.BLACK)));
		btn.setOnMouseReleased(e -> btn.setEffect(new InnerShadow(0, Color.BLACK)));
		btn.setOnAction(e -> this.createEmptyReeks(e.getSource()));
		btn.setPrefHeight(StoneView.baseHeight);
		btn.setPrefWidth(200);
		
		this.getChildren().add(btn);
	}
	
	private void createEmptyReeks(Object source) {
		StoneCollectionView reeks = new StoneCollectionView();
		this.getChildren().remove(source);
		this.getChildren().add(reeks);
		this.getChildren().add((Node) source);
	}
	
	public void addExistingStoneCollection(StoneCollectionView reeks) {
		Button btn = (Button) this.getChildren().get(this.getChildren().size()-1);
		this.getChildren().add(reeks);
		btn.toFront();
	}
	
	private void createCollections() {
		//Get reeksen from dc en geef weer.
		List<StoneCollection> reeksen = dc.giveCollectionsInGame(); 
		for (StoneCollection reeks: reeksen) {
			StoneCollectionView rv = new StoneCollectionView(reeks);
			this.getChildren().add(rv);
		}
	}
}
