package com.miquelvv.rummikub.actions;

import com.miquelvv.rummikub.core.*;

public class SplitRowAction extends Action {
	
	private RummikubStoneCollection rummikubSequence;
	private Stone fromStone;
	private Player player;
	private PlayerBoard playerBoard;
	
	public SplitRowAction(RummikubStoneCollection rummikubSequence, Stone stone) {
		this.rummikubSequence = rummikubSequence;
		this.fromStone = stone; 
	}

	public void undo() {}

	public void execute() {
		((Row) rummikubSequence).splitRow(fromStone);
	}
	
	public void setPlayer(Player player) {
		this.player = player;
	}

	public void setPlayerBoard(PlayerBoard playerBoard) {
		this.playerBoard = playerBoard;
	}

}
