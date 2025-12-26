package com.miquelvv.rummikub.core;

import com.miquelvv.rummikub.exceptions.IncorrectPlayerAmountException;
import com.miquelvv.rummikub.actions.ActionType;
import com.miquelvv.rummikub.exceptions.AlreadyAddedException;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Zoals de naam doet vermoeden beheert de klasse spel, het spel.
 * test
 */

public class RummikubGame implements Game{

	private static final int MIN_AMOUNT = 2;
	private static final int MAX_AMOUNT = 4;
	
	private List<Player> players;
	private int amountOfPlayers;
	private Pot pot;
	private GameBoard gameBoard;
	private Score score; 
	private Turn currentTurn;

	private int turns=0; // Meerwaarde om aantal beurten bij te houden? - SGL
	 
	/**
	 * De constructor initialiseert het spel met het meegegeven aantal spelers. Eens aangemaakt
	 * kan het aantal spelers niet meer vervangen worden.
	 * @param amountOfPlayers Het aantal spelers. Minimum 2 en maximum 4
	 */
	public RummikubGame(int amountOfPlayers) {
		setAmountOfPlayers(amountOfPlayers);
		players = new ArrayList<>();
		gameBoard = new GameBoard();
	}
	
	private void setAmountOfPlayers(int amountOfPlayers) {
		if (amountOfPlayers < MIN_AMOUNT || amountOfPlayers > MAX_AMOUNT  )
			throw new IncorrectPlayerAmountException("Aantal moet tussen " + MIN_AMOUNT+ " en " + MAX_AMOUNT +" liggen"); 
		this.amountOfPlayers = amountOfPlayers; 
	}
	
	/**
	 * <strong>isSpelVol</strong> zal controleren of het aantal spelers gelijk is aan het totale verwachte aantal.
	 * @return true indien vol, false indien nog niet vol.
	 */
	public boolean isGameFull() {
		return (players.size()==amountOfPlayers);			
	}

	/**
	 * <strong>voegSpelerToe</strong> Voegt een aangemelde speler toe aan het spel.
	 * @param player De aangemelde speler.
	 * @throws AlreadyAddedException Indien de speler al in de spelerslijst zit.
	 */
	public void addPlayer(Player player) throws AlreadyAddedException{
		if (!isGameFull()) {
			if(players.contains(player)) {
				throw new AlreadyAddedException(String.format("Speler : %s zit al in het spel.", player.getName()));
			}
			players.add(player);
		}
	}
	
	//UC2
	public void startGame() throws IllegalStateException{
		if (!isGameFull()) throw new IllegalStateException("Niet alle spelers zijn aangemeld");
		
		pot = new Pot();
		determineSequence();
		
		for (Player player:players) {
			((RummikubPlayer) (player)).setStones(pot.dealFirstHand()); 
		}
		
		currentTurn = new Turn((RummikubPlayer) players.get(0));
		//setNextPlayer();
	}
	
	/**
	 * <strong>bepaalVolgorde</strong> plaatst de spelers in een willekeurige volgorde.
	 */
	private void determineSequence() {
		Collections.shuffle(players);
	}

	/**
	 * <strong>setVolgendeSpeler</strong> kijkt wie aan de beurt is en geeft de volgende speler aan
	 * @return de eerstvolgende speler die aan zet is
	 */
	/* 
	public Speler setNextPlayer(){
		turns = (turns +1)  % getAmountOfPlayers();
		return (players.get(turns));	
	} */
	
	/**
	 * <strong>geefHuidigeSpeler</strong> kijkt naar de huidige beurt en geeft wie nu aan zet is
	 * @return de speler die in de huidige beurt aan zet is.
	 */
	public Player returnCurrentPlayer() {
		return currentTurn.getCurrentPlayer();
	}

	/**
	 * <strong>getAantalSpelers</strong> geeft het aantal <em>aangemelde</em> spelers terug.
	 * @return Het aantal aangemelde spelers. Niet het totale aantal spelers nodig voor dit spel!
	 */
	public int getAmountOfPlayers() {
		return players.size();
	}
	
	/**
	 * <strong>getSpelers</strong> geeft de lijst met alle aangemelde spelers terug.
	 * @return Een lijst met alle aangemelde spelers.
	 */
	public List<Player> getPlayers() {
		return this.players;
	}
	
	public List<StoneCollection> getSequencesInGameBoard() {
		return gameBoard.getStoneCollections();
	}
	
	public void determineScore() {
		int totalScore = 0;
		Player winner = null;
		
		for (Player player : players) {
			if (player.getValueOfStones() != 0) 
				totalScore += player.getValueOfStones(); 
			else 
				winner = player;
		}
		
		if (winner != null) {
			score = new Score(winner);
			score.setScore(totalScore);
		}
		
	}
	
	/**
	 * <strong>stopBeurt</strong> kijkt na of de speler acties heeft uitgevoerd, 
	 * zoniet wordt een steen uit Pot genomen
	 */
	public void stopTurn() {
		if (!currentTurn.bevatActies()) {
			Stone newStones = pot.giveRandomStone();
			((RummikubPlayer) currentTurn.getCurrentPlayer()).takeStone(newStones);
		}	
		startNextTurn();	
	}
	
	/**
	 * <strong>startVolgendeBeurt<strong> kijkt wie de volgende speler is en start een nieuwe beurt op.
	 */
	private void startNextTurn() {
		
		// bepaal volgende speler
		int indexCurrentPlayer = players.indexOf(currentTurn.getCurrentPlayer());
		RummikubPlayer nextPlayer = (RummikubPlayer) players.get((indexCurrentPlayer + 1) % getAmountOfPlayers());
		
		// start nieuwe beurt
		currentTurn = new Turn(nextPlayer);
	}
	
	
	/**
	 * <strong>beurtBevatActies</strong> geeft aan of er reeds uitgevoerde acties werden gedaan in de huidige beurt
	 * @return true indien er reeds acties werden uitgevoerd
	 */
	public boolean turnContainsActions() {
		return currentTurn.bevatActies();
	}
	
	/**
	 * <strong>maakActieOngedaan</strong> haalt de laatst uitgevoerde actie op en maakt deze ongedaan
	 */
	public void undoActions() {
		currentTurn.maakActieOngedaan();
	}
	
	/**
	 * <strong>maakAlleActiesOngedaan</strong> loopt alle uitgevoerde acties ad en maakt deze allemaak ongedaan
	 */
	public void undoAllActions() {
		// TODO Nog te implementeren na uitwerken Acties
	}
	
    /**
     * <strong>legAan</strong> krijgt een steen en een reeks waaraan deze steen toegevoegd wordt
     * @param stone is de toe te voegen steen
     * @param reeksId is het id van de reeks waaraan de steen toegevoegd dient te worden
     */
    public void layStone(Stone stone, int reeksId) {
    	RummikubStoneCollection rummikubSequence = (RummikubStoneCollection) gameBoard.getCollectionWithId(reeksId);
    	currentTurn.addAction(ActionType.LAY_STONE, rummikubSequence, stone);
    }
    
    /**
     * <strong>splitsReeks</strong> krijgt een reeks en de steen vanaf waar de reeks gesplitst wordt
     * @param stone vanaf waar de reeks gesplitst wordt
     * @param reeksId is het id van de reeks die gesplitst wordt
     */
    public void splitSequence(Stone stone, int reeksId) {
    	RummikubStoneCollection rummikubSequence = (RummikubStoneCollection) gameBoard.getCollectionWithId(reeksId);
    	currentTurn.addAction(ActionType.SPLIT_ROW, rummikubSequence, stone);
    }
    
    /**
     * <strong>verplaatsNaarWerkveld</strong> veplaatst een steen uit het speelveld naar het werkveld
     * @param stone die verplaatst moet worden
     * @param reeksId is het id van de reeks waaruit deze afkomstig is
     */
    public void moveToPlayerBoard(Stone stone, int reeksId) {
    	RummikubStoneCollection rummikubSequence = (RummikubStoneCollection) gameBoard.getCollectionWithId(reeksId);
    	currentTurn.addAction(ActionType.STONE_TO_PLAYERBOARD, rummikubSequence, stone);
    }
    
    /**
     * <strong>vervangJoker</strong> vervangt een joker uit het speelveld met een steen van de Speler of uit het werkveld
     * @param stone is een steen uit werkveld of van de speler
     * @param reeksId is het id van de reeks waarin de joker zich bevindt
     */
    public void replaceJoker(Stone stone, int reeksId) {
    	RummikubStoneCollection rummikubSequence = (RummikubStoneCollection) gameBoard.getCollectionWithId(reeksId);
    	currentTurn.addAction(ActionType.REPLACE_JOKER, rummikubSequence, stone);
    }
	
    public void resetTurn() {
    	currentTurn.resetBeurt();
    }
	
}
