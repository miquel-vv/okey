package com.miquelvv.rummikub.actions;

import com.miquelvv.rummikub.core.*;

public class LayStoneAction extends Action {

	private RummikubStoneCollection rummikubCollection;
	private Stone stone;
	private Player player;
	private PlayerBoard playerBoard;
	private boolean stoneFromPlayerBoard = false;
	
	public LayStoneAction(RummikubStoneCollection rummikubSequence, Stone stone) {
		this.rummikubCollection = rummikubSequence;
		this.stone = stone; 
	}
	
	public void undo() {
		rummikubCollection.removeStone(stone);
		if(stoneFromPlayerBoard) {
			playerBoard.addStone(stone);
		} else {
			((RummikubPlayer) player).takeStone(stone);
		}
	}
	
	public void execute() {
		if (playerBoard.containsStone(stone)) {
			setSteenUitWerkveld(true);
			playerBoard.removeStone(stone);
		} else {
			((RummikubPlayer) player).removeStone(stone);
		}
		rummikubCollection.addStone(stone);
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

	public void setPlayerBoard(PlayerBoard playerBoard) {
		this.playerBoard = playerBoard;
	}
	
	public void setSteenUitWerkveld(Boolean fromPlayerBoard) {
		this.stoneFromPlayerBoard = fromPlayerBoard;
	}
	
}
