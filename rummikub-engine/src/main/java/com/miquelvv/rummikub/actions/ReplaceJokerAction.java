package com.miquelvv.rummikub.actions;

import com.miquelvv.rummikub.core.*;

public class ReplaceJokerAction extends Action {
	
	private RummikubStoneCollection inCollection;
	private Stone forStone;
	private Stone joker;
	private Player player;
	private PlayerBoard playerBoard;
	private boolean stoneFromPlayerBoard = false;
	
	public ReplaceJokerAction(RummikubStoneCollection rummikubReeks, Stone steen) {
		this.inCollection = rummikubReeks;
		this.forStone = steen;
	}

	public void undo() {
		if(stoneFromPlayerBoard) {
			playerBoard.removeStone(joker);
			playerBoard.addStone(forStone);
		} else {
			((RummikubPlayer) player).removeStone(joker);
			((RummikubPlayer) player).takeStone(forStone);;
		}
		
	}

	public void execute() {

		joker = inCollection.replaceJoker(forStone);
		
		if(playerBoard.containsStone(forStone)) {
			setSteenUitWerkveld(true);
			playerBoard.removeStone(forStone);
			playerBoard.addStone(forStone);
		} else {
			((RummikubPlayer) player).removeStone(forStone);
			((RummikubPlayer) player).takeStone(joker);;
		}
		
	}
	
	public void setPlayer(Player speler) {
		this.player = speler;
	}

	public void setPlayerBoard(PlayerBoard werkveld) {
		this.playerBoard = werkveld;
	}
	
	public void setSteenUitWerkveld(Boolean uitWerkveld) {
		this.stoneFromPlayerBoard = uitWerkveld;
	}
	
}
