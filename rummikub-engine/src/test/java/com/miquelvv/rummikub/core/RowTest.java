package com.miquelvv.rummikub.core;

import java.util.ArrayDeque;
import java.util.Deque;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class RowTest {
	
	private Row existingRow;
	private Row emptyRow;

	@BeforeEach
	public void setUp() {
		emptyRow = new Row();
		
		Stone redEight = new RummikubStone(Color.RED,8);
		Stone blueEight = new RummikubStone(Color.RED,9);
		
		Deque<Stone> stones = new ArrayDeque<>();
		stones.add(redEight);
		stones.add(blueEight);
		
		existingRow = new Row(stones);
	}
	
	@ParameterizedTest
	@ValueSource(ints= {0, 8,9,10,3})
	public void testLegStoneAan_ongeldigeStone(int waarde) {
		Stone steen;
		if(waarde==10) {
			steen = new RummikubStone(Color.BLACK, waarde);
		} else if (waarde==0) {
			steen = null;
		} else  {
			steen = new RummikubStone(Color.RED, waarde);
		}
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> existingRow.addStone(steen));
	}
	
	@ParameterizedTest
	@ValueSource(ints={7,10,25})
	public void testLegStoneAan_geldigeStone(int waarde) {
		Stone steen = (waarde==25) ? new RummikubStone(Color.JOKER, waarde):new RummikubStone(Color.RED, waarde);

		int aantalStenenVooraf;
		if (waarde==7) {
			aantalStenenVooraf = emptyRow.getAmountOfStones();
			Assertions.assertDoesNotThrow(()->emptyRow.addStone(steen));
			Assertions.assertEquals(aantalStenenVooraf + 1, emptyRow.getAmountOfStones());
		} else {
			aantalStenenVooraf = existingRow.getAmountOfStones();
			Assertions.assertDoesNotThrow(() -> existingRow.addStone(steen));
			Assertions.assertEquals(aantalStenenVooraf + 1, existingRow.getAmountOfStones());
		}
	}
	
	@Test
	public void testLayStone_RowIsFull() {
		for (int i=1; i<14; i++) {
			Stone stone = new RummikubStone(Color.BLUE, i);
			emptyRow.addStone(stone);
		}
		Assertions.assertThrows(IllegalArgumentException.class, () -> emptyRow.addStone(new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE)));
	}
	
	@Test
	public void testNeemStoneWeg() {
		Stone bestaandeStone = new RummikubStone(Color.RED, 8);
		Assertions.assertThrows(IllegalArgumentException.class, () -> existingRow.addStone(bestaandeStone));
		existingRow.removeStone(bestaandeStone);
		Assertions.assertDoesNotThrow(() -> existingRow.addStone(bestaandeStone));
		
		Stone onbestaandeStone = new RummikubStone(Color.RED, 4);
		Assertions.assertThrows(IllegalArgumentException.class, () -> existingRow.removeStone(onbestaandeStone));
	}
	
	@Test
	public void testVervangJoker_geldigeVervangStoneRand() {
		Stone joker1 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		Stone joker2 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		
		existingRow.addStone(joker1);
		existingRow.addStone(joker2);
		
		Stone steenZeven = new RummikubStone(Color.RED, 7);
		Stone steenTien = new RummikubStone(Color.RED, 10); //De joker wordt automatisch vooraan geplaatst. Rij moet dus slim genoeg zijn om evt. joker naar achter te verplaatsen.
		
		Assertions.assertDoesNotThrow(() -> existingRow.replaceJoker(steenTien));
		Assertions.assertDoesNotThrow(() -> existingRow.replaceJoker(steenZeven));
		Assertions.assertDoesNotThrow(() -> existingRow.removeStone(steenTien));
		Assertions.assertDoesNotThrow(() -> existingRow.removeStone(steenZeven));
	}
	
	@Test
	public void testVervangJoker_vervangInMidden() {
		Stone eersteStone = new RummikubStone(Color.BLUE, 4);
		Stone joker = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		Stone laatsteStone = new RummikubStone(Color.BLUE, 6);
		Stone equivalentJoker = new RummikubStone(Color.BLUE, 5);
		
		emptyRow.addStone(laatsteStone);
		emptyRow.addStone(joker);
		emptyRow.addStone(eersteStone);
		
		Stone[] oorspronkelijk = emptyRow.getStones();
		Assertions.assertEquals(Color.JOKER, oorspronkelijk[1].getColor());
		
		joker = emptyRow.replaceJoker(equivalentJoker);
		Stone[] nieuw = emptyRow.getStones();
		Assertions.assertEquals(Color.BLUE, nieuw[1].getColor());
		Assertions.assertEquals(RummikubStone.JOKER_VALUE, joker.getValue());
		
		for(int i=0; i<3; i++) {
			Assertions.assertEquals(4 + i, nieuw[i].getValue());
		}
	}
	
	@Test
	public void testVervangJoker_geenJokerInSerie() {
		Stone zwarteStone = new RummikubStone(Color.BLACK, 8);
		Assertions.assertThrows(IllegalArgumentException.class, () -> existingRow.replaceJoker(zwarteStone));
	}
	
	@Test
	public void testVervangJoker_ongeldigeVervangStone() {
		Stone verkeerdeKleur = new RummikubStone(Color.BLACK, 7);
		Stone verkeerdeWaarde = new RummikubStone(Color.RED, 8);
		
		Stone joker1 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		Stone joker2 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		
		existingRow.addStone(joker1);
		existingRow.addStone(joker2);
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> existingRow.replaceJoker(verkeerdeKleur));
		Assertions.assertThrows(IllegalArgumentException.class, () -> existingRow.replaceJoker(verkeerdeWaarde));
	}
}
