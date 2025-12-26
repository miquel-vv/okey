package com.miquelvv.rummikub.core;

import java.util.Deque;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayDeque;

public class Row extends RummikubStoneCollection {
	
	private Color color;
	
	public Row() {
		this(new ArrayDeque<Stone>());
	}
	
	public Row(Deque<Stone> stones) {
		super(new ArrayDeque<Stone>());
		for (Stone stone:stones) {
			addStone(stone);
		}
	}
	
	private Deque<Stone> getStonesAsDeque(){
		return (Deque<Stone>) stones;
	}

	@Override
	public void addStone(Stone steen) {
		validateNull(steen);
		validateColor(steen);
		
		if (isFirstStone()) {
			getStonesAsDeque().addFirst(steen);
			return;
		}
		
		if (fitsAtFrontAndAdjustJokerValueIfNeeded(steen)) {
			getStonesAsDeque().addFirst(steen);
		} else if (fitsAtBackAndAdjustJokerValueIfNeeded(steen)) {
			getStonesAsDeque().addLast(steen);
		} else {
			throw new IllegalArgumentException(String.format("De steen met waarde %s kon niet in de rij worden geplaatst.", steen.getValue()));
		}
	}
	
	private boolean isFirstStone() {
		return stones.size()==0;
	}
	
	private void validateNull(Stone steen) {
		if (steen==null) {
			throw new IllegalArgumentException("Kan geen null steen toevoegen aan de rij.");
		}
	}
	
	private void validateColor(Stone steen) {
		if (steen.getColor() == Color.JOKER) {
			return;
		}
		
		if (color == null) {
			color = steen.getColor();
		}
		
		if (color != steen.getColor()) {
			throw new IllegalArgumentException(String.format("De kleur van de steen %s past niet in de kleur van de rij (%s)", steen.getColor(), color));
		}
	}
	
	private boolean fitsAtFrontAndAdjustJokerValueIfNeeded(Stone steen) {
		Stone eersteSteen = getStonesAsDeque().getFirst();
		if (steen.isJoker() && (eersteSteen.getValue() > RummikubStone.MIN_VALUE)) {
			((RummikubStone) steen).setJokerValueInRow(eersteSteen.getValue()-1);
		}
		return steen.getValue() == (eersteSteen.getValue() - 1);
	}
	
	private boolean fitsAtBackAndAdjustJokerValueIfNeeded(Stone steen) {
		Stone laatsteSteen = getStonesAsDeque().getLast();
		if (steen.isJoker() && (laatsteSteen.getValue() < RummikubStone.MAX_VALUE)) {
			((RummikubStone) steen).setJokerValueInRow(laatsteSteen.getValue()+1);
		}
		return steen.getValue() == (laatsteSteen.getValue() + 1);
	}

	@Override
	public Stone removeStone(Stone steen) {
		if(steen.isJoker()) {
			return removeJokerAndUpdateValue(steen);
		} else {
			return removeOrdinaryStone(steen);
		}
	}
	
	private Stone removeJokerAndUpdateValue(Stone steen) {
		Stone joker;
		if (getStonesAsDeque().getFirst().isJoker()) {
			joker = removeJokerAtEdge("VOORAAN");
		} else if (getStonesAsDeque().getLast().isJoker()) {
			joker = removeJokerAtEdge("ACHTERAAN");
		} else {
			throw new IllegalArgumentException("Geen joker gevonden op de eerste of laatste plaats.");
		}
		return joker;
	}
	
	private Stone removeJokerAtEdge(String positie) {
		Stone joker;
		switch (positie) {
		case "VOORAAN":
			joker = getStonesAsDeque().removeFirst();
			break;
		case "ACHTERAAN":
			joker = getStonesAsDeque().removeLast();
			break;
		default:
			throw new IllegalArgumentException(String.format("Positie moet 'VOORAAN' of 'ACHTERAAN' zijn, niet '%s'", positie));
		}
		((RummikubStone) joker).setJokerValueInRow(RummikubStone.JOKER_VALUE);
		return joker;
	}
	
	private Stone removeOrdinaryStone(Stone steen) {
		if (steen.equals(getStonesAsDeque().getFirst())) {
			return getStonesAsDeque().removeFirst();
		} else if (steen.equals(getStonesAsDeque().getLast())) {
			return getStonesAsDeque().removeLast();
		} else {
			throw new IllegalArgumentException("De te verwijderen steen stond niet op de eerste of laatste plaats.");
		}
	}

	@Override
	public Stone replaceJoker(Stone steen) {
		if (containsJokerAtTheEdge()) {
			try {
				return replaceJokerFromEdge(steen);
			} catch (IllegalArgumentException e) {
				//Kan zijn dat een tweede joker vervangen wordt die in het midden zit.
			}  
		}
		return replaceJokerInMiddle(steen);
	}
	
	private boolean containsJokerAtTheEdge() {
		return getStonesAsDeque().getFirst().isJoker() || getStonesAsDeque().getLast().isJoker();
	}
	
	private Stone replaceJokerInMiddle(Stone steen) {
		Stone joker;
		
		validateColor(steen);
		
		List<Stone> stenenList = stones.stream().collect(Collectors.toList());
		int aantalStenen = stones.size();
		
		for (int i=1; i<(aantalStenen-1); i++) { //Skipping first and last
			Stone rijSteen = stenenList.get(i);
			if (rijSteen.isJoker() && (rijSteen.getValue() == steen.getValue())) {
				joker = stenenList.remove(i);
				((RummikubStone) joker).setJokerValueInRow(RummikubStone.JOKER_VALUE);
				stenenList.add(i, steen);
				stones = stenenList.stream().collect(Collectors.toCollection(ArrayDeque::new));
				return joker;
			}
		}
		
		throw new IllegalArgumentException("Kon geen joker vervangen.");
	}
	
	private Stone replaceJokerFromEdge(Stone steen) {
		Stone joker;
		Stone eersteSteen = getStonesAsDeque().getFirst();
		Stone laatsteSteen = getStonesAsDeque().getLast();
		
		if (eersteSteen.isJoker() && (steen.getValue() == eersteSteen.getValue())) {
			joker = removeJokerAtEdge("VOORAAN");
			resetLayStoneWhenInvalid(steen, joker);
		} else if (laatsteSteen.isJoker() && (steen.getValue() == laatsteSteen.getValue())) {
			joker = removeJokerAtEdge("ACHTERAAN");
			resetLayStoneWhenInvalid(steen, joker);
		} else if (eersteSteen.isJoker() && fitsAtBackAndAdjustJokerValueIfNeeded(steen)) {
			joker = removeJokerAtEdge("VOORAAN");
			resetLayStoneWhenInvalid(steen, joker);
		} else if (laatsteSteen.isJoker() && fitsAtFrontAndAdjustJokerValueIfNeeded(steen)) {
			joker = removeJokerAtEdge("ACHTERAAN");
			resetLayStoneWhenInvalid(steen, joker);
		} else {
			throw new IllegalArgumentException("Joker uit rand kon niet vervangen worden.");
		}
		
		return joker;
	}
	
	private void resetLayStoneWhenInvalid(Stone steen, Stone joker) {
		try {
			addStone(steen);
		} catch (IllegalArgumentException e) {
			addStone(joker);
			throw new IllegalArgumentException("De aangegeven steen, pastte niet in de rij");
		}
	}
	
	// Moet verder ingevuld worden
	public void splitRow(Stone fromStone) {
		Deque<Stone> newRow = new ArrayDeque<Stone>(); 
		
		if (getStonesAsDeque().getLast() != fromStone) {
			while (getStonesAsDeque().getLast() != fromStone) { 
				newRow.addFirst(getStonesAsDeque().removeLast());
			}
		}
		newRow.addFirst(getStonesAsDeque().removeLast());
	}
}
