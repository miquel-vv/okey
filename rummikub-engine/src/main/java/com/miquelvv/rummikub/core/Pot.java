package com.miquelvv.rummikub.core;

import java.util.ArrayDeque;
import java.util.ArrayList;
//UC2
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Queue;

/**
 * Klasse Pot beheert de pot van ongebruikte stenen
 *
 */
public class Pot {

	private Queue<Stone> stones;
	
	/**
	 * De constructor maakt een instantie van pot en creëert een list stenen
	 * door de maakPot-methode aan te roepen
	 */
	public Pot(){
		setStones(new ArrayDeque<>());
		createPot();
	}
	
	/**
	 * <strong>maakPot</strong> vult de pot met de nodige stenen in een willekeurige volgorde.
	 */
	private void createPot() {
	
	    for (Color stoneColor : EnumSet.range(Color.BLACK, Color.YELLOW)) {
		   for (int j = RummikubStone.MIN_VALUE; j <= RummikubStone.MAX_VALUE; j++) {
				Stone firstStone = new RummikubStone (stoneColor, j);
				Stone secondStone =  new RummikubStone (stoneColor, j);
				this.getStones().add(firstStone);
				this.getStones().add(secondStone);
			}
	    }
	    
	    Stone firstJoker = new RummikubStone(Color.JOKER,RummikubStone.JOKER_VALUE);
		Stone secondJoker = new RummikubStone(Color.JOKER,RummikubStone.JOKER_VALUE);
	    
	    this.getStones().add(firstJoker);
	    this.getStones().add(secondJoker);
	    
	    List<Stone> list = new ArrayList<>( this.stones );
	    Collections.shuffle(list);
	    this.stones = new ArrayDeque<>( list);
	}

	/**
	 * <strong>neemSteen</strong> geeft een steen uit de pot terug
	 * @return een willekeurige steen uit de pot.
	 */
	public Stone takeStone() {
	    return getStones().remove();
	}
	
	/**
	 * <strong>geefStartHand</strong> de stenen teruggeven die een speler nodig heeft aan het begin van een spel
	 * @return 14 willekeurige stenen uit de pot.
	 */
	public List<Stone> dealFirstHand() {
		Queue<Stone> hand = new  ArrayDeque<>();
		for (int i = 0; i < RummikubStone.MAX_VALUE+1; i++) { 
			hand.add(takeStone());
		}
		return new ArrayList<>( hand );
	}
	
	/**
	 * <strong>geefRandomSteen</strong> geeft een steen uit de pot terug
	 * @return een willgekeurige steen uit de pot.
	 */
	public Stone giveRandomStone() {
		return takeStone() ;
	}

	/**
	 * <strong>getStenen</strong> geeft alle stenen in de pot terug
	 * @return een list van de stenen die in de pot aanwezig zijn.
	 */
	public Queue<Stone> getStones() {
		return stones;
	}

	/**
	 * <strong>setStenen</strong> zal meerdere stenen aan de pot toevoegen
	 * @param stenen: de stenen die aan de pot worden toegevoegd.
	 */
	public void setStones(Queue<Stone> stenen) {
		this.stones = stenen;
	}
}

