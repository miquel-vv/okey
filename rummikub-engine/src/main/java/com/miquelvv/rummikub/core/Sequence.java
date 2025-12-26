package com.miquelvv.rummikub.core;

import java.util.List;
import java.util.ArrayList;

public class Sequence extends RummikubStoneCollection {
	
	private int numberValue;
	
	public Sequence() {
		this(new ArrayList<>());
	}
	
	public Sequence(List<Stone> stones) {
		super(new ArrayList<>());
		for(Stone steen : stones) {
			addStone(steen);
		}
	}
	
	@Override
	public void addStone(Stone stone) {
		if (sequenceIsFull()) {
			throw new IllegalArgumentException("Er kan geen steen meer bij deze serie gelegd worden.");
		}
		validateNull(stone);
		validateValue(stone);
		validateColor(stone);
		
		stones.add(stone);
	}
	
	private boolean sequenceIsFull() {
		return stones.size() == 4;
	}
	
	private void validateNull(Stone steen) {
		if (steen == null) {
			throw new IllegalArgumentException("De geleverde steen was null.");
		}
	}
	
	private void validateValue(Stone stone) {
		if(numberValue==0) {
			numberValue = stone.getValue();
		} else if (numberValue != stone.getValue() && stone.getValue() != 25) {
			throw new IllegalArgumentException(
					String.format("De waarde van de steen (%s) voldoet niet aan de waardes van de Serie (%s). %n",
								stone.getValue(), numberValue)
				);
		}
	}
	
	private void validateColor(Stone stone) {
		if(stone.isJoker()) {
			return;
		}
		
		if(stones.contains(stone)) {
			throw new IllegalArgumentException(String.format("De steen met kleur %s zit al in de serie.", stone.getColor()));
		}
	}

	@Override
	public Stone removeStone(Stone steen) {
		if(!stones.contains(steen)) {
			throw new IllegalArgumentException("De gekozen steen zit niet in de serie.");
		}
		
		stones.remove(steen);
		return steen;
	}

	@Override
	public Stone replaceJoker(Stone steen) {
		Stone joker = giveJoker();
		removeStone(joker);
		try {
			addStone(steen);
		} catch (IllegalArgumentException e) {
			addStone(joker);
			throw new IllegalArgumentException(e.getMessage());
		}
		return joker;
	}
	
	private Stone giveJoker() {
		for(Stone steen : stones) {
			if(steen.isJoker()) {
				return steen;
			}
		}
		throw new IllegalArgumentException("Geen joker in de serie");
	}
}
