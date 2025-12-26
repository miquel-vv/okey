package com.miquelvv.rummikub.core;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {
	private List<StoneCollection> stoneCollections;
	
	public GameBoard() {
		stoneCollections = new ArrayList<>();
	}
	
	public void addStoneCollection(RummikubStoneCollection rummikubReeks) {
		stoneCollections.add(rummikubReeks);
	}
	
	public void mergeTwoRows(Row reeks1, Row reeks2) {
		Stone[] mergeTwoRows = reeks2.getStones();
		for (Stone stone : mergeTwoRows) {
			reeks1.addStone(stone);
		}
		removeCollection(reeks2);
	}
	
	private void removeCollection(StoneCollection reeks) {
		stoneCollections.remove(reeks);
	}
	
	public List<StoneCollection> getStoneCollections() {
		return stoneCollections;
	}
	
	public StoneCollection getCollectionWithId(int id) {
		for(StoneCollection rummikubReeks : stoneCollections) {
			if (rummikubReeks.getId() == id) {
				return rummikubReeks; 
			}
		}
		return null;
	}
}
