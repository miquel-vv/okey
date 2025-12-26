package com.miquelvv.rummikub.core;

import java.util.ArrayList;
import java.util.List;

public class Hand extends RummikubStoneCollection {
	
	public Hand() {
		super(new ArrayList<>());
	}
	
	@Override
	public void addStone(Stone steen) {
		if(!steen.isPlayed()) {
			super.addStone(steen);
		}
	}
	
	public void setStenen(List<Stone> stenen) {
		this.stones = stenen;
	}
	
	public int getWaardeStenen() {
		int waarde = 0;
		for (Stone steen : stones) {
			waarde += steen.getValue();
		}
		
		return waarde;
	}
}
