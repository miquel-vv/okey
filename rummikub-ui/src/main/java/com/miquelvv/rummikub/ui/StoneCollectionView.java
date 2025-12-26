package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;
import java.util.ListIterator;

import com.miquelvv.rummikub.core.StoneCollection;
import com.miquelvv.rummikub.core.Stone;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class StoneCollectionView extends HBox implements StoneViewContainer {
	
	private StoneCollection reeks;
	
	public StoneCollectionView() {
		setStyling();
		setDragAndDropEvents();
	}
	
	public StoneCollectionView(StoneCollection reeks) {
		setStyling();
		setDragAndDropEvents();
		this.setStoneCollection(reeks);
		addStenen();
	}
	
	private void addStenen() {
		boolean first = true;
		for(Stone stone: reeks.getStones()) {
			if (!first) {
				this.getChildren().add(createPaddingRectangle());
			}
			this.getChildren().add(new StoneView(stone));
			first = false;
		}
	}
	
	private void setStyling() {
		CornerRadii corners = new CornerRadii(5.5, 5.5, 5.5, 5.5, false);
		this.setBackground(new Background(new BackgroundFill(Color.rgb(33, 33, 33, 0.3), corners, Insets.EMPTY)));
		this.setPrefHeight(StoneView.baseHeight);
		this.setPrefWidth(200);
	}
	
	public void setStoneCollection(StoneCollection reeks) {
		this.reeks = reeks;
	}
	
	@Override
	public void addStone(StoneView steen, double x, double y) {
		if (this.getChildren().size()==0) {
			this.getChildren().add(steen);
			return;
		}
		double halfway = getCenterOfChildren();
		if (x < halfway) {
			this.getChildren().add(0, createPaddingRectangle());
			this.getChildren().add(0, steen);
		} else {
			this.getChildren().add(createPaddingRectangle());
			this.getChildren().add(steen);
		}
	}
	
	public void addSteenAtBack(StoneView steen) {
		if (this.getChildren().size() !=0 ) {
			this.getChildren().add(createPaddingRectangle());
		}
		this.getChildren().add(steen);
	}
	
	private double getCenterOfChildren() {
		if(this.getChildren().size()==0) {
			return 0;
		}
		
		Node lastStone = this.getChildren().get(this.getChildren().size()-1);
		Node firstStone = this.getChildren().get(0);
		Bounds boundsLastStone = lastStone.localToScene(lastStone.getBoundsInLocal());
		Bounds boundsFirstStone = firstStone.localToScene(firstStone.getBoundsInLocal());
		return (boundsLastStone.getMaxX() - boundsFirstStone.getMinX())/2 + boundsFirstStone.getMinX();
	}

	@Override
	public void removeStoneView(StoneView steen) {
		removePadding(steen);
		this.getChildren().remove(steen);
	}
	
	private void removePadding(StoneView steen) {
		int index = this.getChildren().indexOf(steen);
		if(!removePaddingAtIndex(index+1)) {
			//No padding removed on the right, check the left.
			removePaddingAtIndex(index-1);
		}
	}
	
	private boolean removePaddingAtIndex(int index) {
		try {
			this.getChildren().remove(index);
			return true;
		} catch (IndexOutOfBoundsException e) {
			return false;
		}
	}

	public void swapSteenForJoker(StoneView joker, StoneView steen) {
		SpeelScherm parent = (SpeelScherm) this.getParent().getParent();
		PlayerBoardView werkveld = parent.getPlayerBoard();
		this.getChildren().replaceAll(s -> {
			return s.equals(joker)?steen:s;
		});
		werkveld.addStone(joker,0,0);
	}
	
	private Rectangle createPaddingRectangle() {
		Rectangle padding = new Rectangle(8, StoneView.baseHeight);
		padding.setFill(Color.TRANSPARENT);
		padding.setOnMouseEntered(e -> {
			Image img;
			try {
				img = new Image(getClass().getResource("/split.png").toURI().toString());
			} catch (URISyntaxException e1) {
				throw new RuntimeException(e1);
			}
			ImagePattern imgPattern = new ImagePattern(img);
			padding.setWidth(35);
			padding.setFill(imgPattern);
		});
		padding.setOnMouseExited(e -> {
			padding.setFill(Color.TRANSPARENT);
			padding.setWidth(8);
		});
		padding.setOnMouseClicked(e->{
			this.splitStoneCollectionFromIndex(this.getChildren().indexOf(padding));
		});
		padding.setViewOrder(99999);
		return padding;
	} 
	
	private void splitStoneCollectionFromIndex(int index) {
		StoneCollectionView nieuweStoneCollection = new StoneCollectionView();
		ListIterator<Node> listIterator = this.getChildren().listIterator();
		int i = 0;
		while(listIterator.hasNext()) {
			Node next = listIterator.next();
			if(i>=index) {
				listIterator.remove();
				if (next instanceof StoneView) {
					nieuweStoneCollection.addSteenAtBack((StoneView) next);
				}
			}
			i++;
		}
		SpeelveldView parent = (SpeelveldView) this.getParent();
		parent.addExistingStoneCollection(nieuweStoneCollection);
	}
	
}
