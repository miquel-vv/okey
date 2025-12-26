package com.miquelvv.rummikub.actions;

import com.miquelvv.rummikub.core.Player;
import com.miquelvv.rummikub.core.PlayerBoard;

public abstract class Action {
	
	public abstract void undo();
	public abstract void execute();
	
	protected void validateAction() {}
	
	public abstract void setPlayer(Player player);
	public abstract void setPlayerBoard(PlayerBoard playerBoard);
	
}
