package com.miquelvv.rummikub.actions;

import com.miquelvv.rummikub.core.*;

public class StoneToPlayerBoardAction extends Action {

	private Stone steen;
	private RummikubStoneCollection vanReeks;
	private Player speler;
	private PlayerBoard werkveld;
	
	public StoneToPlayerBoardAction(RummikubStoneCollection rummikubReeks, Stone steen) {
		this.vanReeks = rummikubReeks;
		this.steen = steen;
	}
	
	public void undo() {
		werkveld.removeStone(steen);
		vanReeks.addStone(steen);
	}

	public void execute() {
		vanReeks.removeStone(steen);
		werkveld.addStone(steen);
	}
	
	public void setPlayer(Player speler) {
		this.speler = speler;
	}

	public void setPlayerBoard(PlayerBoard werkveld) {
		this.werkveld = werkveld;
	}
	
}
