package com.miquelvv.rummikub.core;

public class RummikubStone implements Stone {
	
	static final int MAX_VALUE =13;
	static final int MIN_VALUE =1;
	public static final int JOKER_VALUE = 25;
	
	protected int value;
	private Color color;
	private boolean isPlayed;
	
	public RummikubStone (Color color, int value){	
		this.color=color;
		isPlayed=false;
		setValue(value);
	}
	
	private void setValue(int value){
		if ((value > MAX_VALUE || value < MIN_VALUE) && (color != Color.JOKER)) {
			throw new IllegalArgumentException();
		}
		this.value = value;
	}
	
	public int getValue(){
		return value;
	}
	
	public Color getColor(){
		return color;
	}
	
	public boolean isJoker(){
		if (this.color == Color.JOKER){
			return true;
		}
		return false;
	}
	
	public void setJokerValueInRow(int value) {
		if (color != Color.JOKER) {
			throw new IllegalStateException("Kan de waarde van een niet joker niet aanpassen.");
		}
		if ((value > MAX_VALUE || value < MIN_VALUE) && value != JOKER_VALUE) {
			throw new IllegalArgumentException(String.format("De waarde %s zit niet in het bereik [%s:%s]", value, MIN_VALUE, MAX_VALUE));
		}
		
		this.value = value;
	}
	
	@Override
	public boolean isPlayed() {
		return isPlayed;
	}
	
	@Override
	public int hashCode() {
		return ((Integer)(color.hashCode() + value)).hashCode();
	}
	
	@Override
	public boolean equals(Object other) {
		if (!(other instanceof RummikubStone)) {
			return false;
		}
		RummikubStone otherStone = (RummikubStone) other;
		boolean sameColor = color.equals(otherStone.getColor());
		boolean sameValue = (value == otherStone.getValue()); 
		return sameColor && sameValue;
	}
}
