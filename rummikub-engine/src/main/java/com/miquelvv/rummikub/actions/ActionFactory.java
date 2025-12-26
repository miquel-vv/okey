package com.miquelvv.rummikub.actions;

import com.miquelvv.rummikub.core.*;

public class ActionFactory {
	
	public Action createAction(ActionType actionType, RummikubStoneCollection rummikubSequence, Stone stone) {
		switch(actionType) {
		case LAY_STONE: 
			return new LayStoneAction(rummikubSequence, stone);
		case SPLIT_ROW: 
			return new SplitRowAction(rummikubSequence, stone);
		case STONE_TO_PLAYERBOARD: 
			return new StoneToPlayerBoardAction(rummikubSequence, stone);
		case REPLACE_JOKER: 
			return new ReplaceJokerAction(rummikubSequence, stone);
		default:
			return null; 
		}
	}
}