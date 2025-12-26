package com.miquelvv.rummikub.core;

import java.util.ArrayList;

public class PlayerBoard extends RummikubStoneCollection {
	
	public PlayerBoard() {
		super(new ArrayList<>());
	}
	
	public boolean containsStone(Stone st) {
		return stones.contains(st);
	}
	
}
