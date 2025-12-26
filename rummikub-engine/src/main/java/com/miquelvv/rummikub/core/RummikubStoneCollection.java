package com.miquelvv.rummikub.core;

import java.util.Collection;

public abstract class RummikubStoneCollection implements StoneCollection {
	
	protected int id;
	protected static int sequenceId = 0;
	protected Collection<Stone> stones;
	
	public RummikubStoneCollection(Collection<Stone> stenen) {
		this.stones = stenen;
		this.id = sequenceId;
		sequenceId++;
	}
	
	public void addStone(Stone steen) {
		stones.add(steen);
	}
	
	public Stone removeStone(Stone steen) {
		if(!stones.contains(steen)) {
			throw new IllegalArgumentException("De gekozen steen zit niet in de serie.");
		}
		stones.remove(steen);
		return steen;
	}
	
	public Stone replaceJoker(Stone steen) {
		throw new IllegalStateException("Een joker kan enkel in een rij of serie vervangen worden.");
	};
	
	public int getAmountOfStones() {
		return stones.size();
	}
	
	public Stone[] getStones() { //Moet een kopie van de lijst teruggeven niet de lijst zelf. Anders zouden stenen kunnen worden toegevoegd zonder controle.
		return (Stone[]) stones.toArray(new Stone[stones.size()]);
	}

	public int getId(){
		return this.id;
	};

}
