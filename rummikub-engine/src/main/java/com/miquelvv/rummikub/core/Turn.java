package com.miquelvv.rummikub.core;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import com.miquelvv.rummikub.actions.Action;
import com.miquelvv.rummikub.actions.ActionFactory;
import com.miquelvv.rummikub.actions.ActionType;

public class Turn {
	
	private Player currentPlayer;
	private PlayerBoard playerBoard;
	private Deque<Action> actions;
	private ActionFactory af; 
	
	public Turn(RummikubPlayer speler) {
		setCurrentPlayer(speler);
		playerBoard = new PlayerBoard();
		actions = new ArrayDeque<>();
		af = new ActionFactory();
	}
	
	private void setCurrentPlayer(RummikubPlayer speler) {
		this.currentPlayer = speler;
	}
	
	public Player getCurrentPlayer() {
		return currentPlayer;
	}
	
	public void addAction(ActionType parameter, RummikubStoneCollection rummikubReeks, Stone steen) {
		Action action = af.createAction(parameter, rummikubReeks, steen);
		action.setPlayer(currentPlayer);
		action.setPlayerBoard(playerBoard);
		action.execute();
		actions.add(action);
	}
	
	public void maakActieOngedaan() {
		if (!actions.isEmpty()) {
			actions.element().undo();
			actions.pop();
		}
	}
	
	public void resetBeurt() {
		while(!actions.isEmpty()) {
			actions.element().undo();
			actions.pop();
		}
	}
	
	/**
	 * <strong>bevatActies</strong> kijkt of de speler tijds de beurt al een actie heeft uitgevoerd.
	 * @return true als er acties werden uitgevoerd.
	 */
	public boolean bevatActies() {
		return !actions.isEmpty();
	}

}
