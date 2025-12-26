package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.miquelvv.rummikub.service.GameController;
import com.miquelvv.rummikub.core.Stone;

import javafx.event.ActionEvent;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.Button;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.paint.Color;


public class SpeelScherm extends StartPaneel {
	
	private List<SpelerIcoon> spelers;
	private SpelerIcoon spelerAanBeurt;
	
	private HandView hand;
	private PlayerBoardView playerBoard;
	
	public SpeelScherm(GameController dc) {
		
		super(dc);
		try {
			dc.startGame();
		} catch (Exception e1) {
			e1.printStackTrace();
		}
	
		
		setGrid();
		try {
			buildGui();
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
	}
	
	private void setGrid() {
		int cols = 12;
		int rows = 12;
		
		for (int i=0;i<cols;i++) {
			ColumnConstraints col = new ColumnConstraints();
			col.setPercentWidth(100.0/cols);
			this.getColumnConstraints().add(col);
		}
		
		for (int i=0;i<rows;i++) {
			RowConstraints row = new RowConstraints();
			row.setPercentHeight(100.0/rows);
			this.getRowConstraints().add(row);
		}
		
	}
	
	@Override
	protected void buildGui() throws URISyntaxException {
		
		this.setBackground(new Background(new BackgroundFill(Color.rgb(0,33,115), CornerRadii.EMPTY, Insets.EMPTY)));
		
		this.setVgap(10); 
	    this.setHgap(5);
	    this.setPadding(new Insets(10, 10, 10, 10));
		
		addLogo();
		addPlayers();
		addActieButtons();
		maakHand();
		updateView();
		maakWerkVeld();
		maakSpeelVeld();
	}
	
	private void maakSpeelVeld() {
		//Tijdelijk voor het opzetten drag and drop.
		SpeelveldView speelveld = new SpeelveldView(dc);
		GridPane.setColumnSpan(speelveld, 8);
		GridPane.setRowSpan(speelveld, 10);
		this.add(speelveld, 2, 0);
	}
	
	private void maakWerkVeld() {
		this.playerBoard = new PlayerBoardView();
		
		GridPane.setColumnSpan(playerBoard, 2);
		GridPane.setRowSpan(playerBoard, 6);
		this.add(playerBoard, 10, 1);
	}

	private void  maakHand(){
		// Controls toevoegen voor hand
		this.hand = new HandView();
		
		GridPane.setColumnSpan(hand, 8);
		GridPane.setRowSpan(hand, 2);
		
		this.add(hand, 2, 10);
	}
	
	private void updateView() {
		updateHandPane(dc.giveActivePlayer().getStones()); 
		//TODO : Update speelveld
	}
	 
	private void updateHandPane(Stone[] stones) {
		// TODO : WisFunctie
		//  Update de hand
		hand.getChildren().removeAll(hand.getChildren());
	    for (Stone stone : stones) {
			StoneView steenView = new StoneView(stone); 
			steenView.setOpacity(1);
			hand.getChildren().add(steenView);
	    }
	}
	 
	private void getSpelers() {
		String naamSpelerAanBeurt = dc.giveActivePlayer().getName();
		Function<String, SpelerIcoon> mapToSpelerIcoon = naam -> new SpelerIcoon(naam);
		String[] spelersNamen = dc.returnPlayers().split("\n");
		
		spelers = Arrays.stream(spelersNamen)
					   .filter(naam -> !naam.equals(naamSpelerAanBeurt))
					   .map(mapToSpelerIcoon)
					   .collect(Collectors.toList());
		
		spelerAanBeurt = new SpelerIcoon(naamSpelerAanBeurt);
	}	
	
	private void addLogo() {
		Image image;
		try {
			image = new Image(getClass().getResource("/rummikub-logo-klein.png").toURI().toString());
			ImageView logo = new ImageView(image);
			logo.setPreserveRatio(true);
			logo.setFitHeight(150);
			logo.setFitWidth(200);
			GridPane.setColumnSpan(logo, 2);
			this.add(logo, 0, 0);
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}	
	}
	
	private void addActieButtons() {
		// Enkel undo en clear als er reeds acties gebeurden
		if (dc.turnContainsActions()) {
			addUndoButton();
			addClearButton();
		}
		addLegAanButton();
		addSplitsReeksButton();
		addSteenNaarWerkveldButton();
		addVervangJokerButton();
		addDoneButton();
	}
	
	private void addUndoButton() {
		Button undoBtn = new ActieButton("Undo", this::undoAction);
		this.add(undoBtn, 10, 7);
		
	}
	
	private void addClearButton() {
		Button clearBtn = new ActieButton("Clear", this::clearAction);
		this.add(clearBtn, 11, 7);	
	}
	
	private void addLegAanButton() {
		Button legAanBtn = new ActieButton("Leg steen aan", this::layStoneAction);
		this.add(legAanBtn, 10, 8);	
	}
	
	private void addSplitsReeksButton() {
		Button splitsReeksBtn = new ActieButton("Splits reeks", this::splitCollectionAction);
		
		this.add(splitsReeksBtn, 11, 8);
	}
	
	private void addSteenNaarWerkveldButton() {
		Button steenNaarWerkveldBtn = new ActieButton("Steen naar werkveld", this::moveStoneToPlayerBoard);
		this.add(steenNaarWerkveldBtn, 10, 9);
		
	}
	
	private void addVervangJokerButton() {
		Button vervangJokerBtn = new ActieButton("Vervang joker", this::replaceJokerAction);
		this.add(vervangJokerBtn, 11, 9);
		
	}
		
	private void addDoneButton() {
		Button doneBtn = new ActieButton("Done", this::endTurn);
		GridPane.setColumnSpan(doneBtn, 2);
		this.add(doneBtn, 10, 10);
	}
	
	private void undoAction(ActionEvent event) {
		dc.undoAction();
		System.out.println("Maak laatste actie ongedaan.");
		updateView();
	}
	
	private void clearAction(ActionEvent event) {
		dc.undoAllActions(); 
		System.out.println("Verwijder laatste actie.");
		updateView();
	}
	
	private void layStoneAction(ActionEvent event) {
		dc.layStone(null, 0); // TODO actie uitwerken
		System.out.println("Leg steen aan.");
		updateView();
	}
	
	private void splitCollectionAction(ActionEvent event) {
		dc.splitCollection(null, 0);// TODO actie uitwerken
		System.out.println("Splits reeks.");
		updateView();
	}
	
	private void moveStoneToPlayerBoard(ActionEvent event) {
		dc.moveStoneToPlayerBoard(null, 0); // TODO actie uitwerken
		System.out.println("Verplaats steen naar werkveld.");
		updateView();
	}
	
	private void replaceJokerAction(ActionEvent event) {
		dc.replaceJoker(null, 0); // TODO actie uitwerken
		System.out.println("vervang Joker.");
		updateView();
	}
	
	private void endTurn(ActionEvent event) {
		dc.playTurn();
		for(SpelerIcoon speler : spelers) {
			this.getChildren().remove(speler);
		}
		this.getChildren().remove(spelerAanBeurt);
		addPlayers();
		updateView();
	}
	
	private void addPlayers() {
		getSpelers();
		
		int i=0;
		for(SpelerIcoon speler:spelers) {
			GridPane.setColumnSpan(speler, 2);
			GridPane.setRowSpan(speler, 2);
			this.add(speler, 0, 1 + 2*i);
			GridPane.setHalignment(speler, HPos.CENTER);
			i++;
		}
		
		GridPane.setColumnSpan(spelerAanBeurt, 2);
		GridPane.setRowSpan(spelerAanBeurt, 2);
		this.add(spelerAanBeurt, 0, 10);
		GridPane.setHalignment(spelerAanBeurt, HPos.CENTER);
	}
	
	public PlayerBoardView getPlayerBoard() {
		return this.playerBoard;
	}
}
