package com.miquelvv.rummikub.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.NullSource;

import java.util.List;
import java.util.ArrayList;

public class SerieTest {
	
	private Sequence bestaandeSerie;
	private Sequence legeSerie;

	@BeforeEach
	public void setUp() {
		legeSerie = new Sequence();
		
		Stone rodeAcht = new RummikubStone(Color.RED,8);
		Stone blauweAcht = new RummikubStone(Color.BLUE,8);
		
		List<Stone> stenen = new ArrayList<>();
		stenen.add(rodeAcht);
		stenen.add(blauweAcht);
		
		bestaandeSerie = new Sequence(stenen);
	}
	
	@ParameterizedTest
	@NullSource
	@EnumSource(value=Color.class, names={"JOKER"}, mode=EnumSource.Mode.EXCLUDE)
	public void testLegStoneAan_ongeldigeSteen(Color kleur) {
		if(kleur == null) {
			Assertions.assertThrows(IllegalArgumentException.class, ()->bestaandeSerie.addStone(null));
		} else if (kleur == Color.RED) {
			Stone steen = new RummikubStone(kleur, 8);
			Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.addStone(steen));
		} else {
			Stone steen = new RummikubStone(kleur, 7);
			Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.addStone(steen));
		}
	}
	
	@ParameterizedTest
	@EnumSource(Color.class)
	public void testLegStoneAan_geldigeSteen(Color kleur) {
		Stone steen = new RummikubStone(kleur, 8);
		int aantalStenenVooraf;
		if (kleur == Color.BLACK || kleur == Color.JOKER) {
			aantalStenenVooraf = bestaandeSerie.getAmountOfStones();
			Assertions.assertDoesNotThrow(() -> bestaandeSerie.addStone(steen));
			Assertions.assertEquals(aantalStenenVooraf + 1, bestaandeSerie.getAmountOfStones());
		} else {
			aantalStenenVooraf = legeSerie.getAmountOfStones();
			Assertions.assertDoesNotThrow(()->legeSerie.addStone(steen));
			Assertions.assertEquals(aantalStenenVooraf + 1, legeSerie.getAmountOfStones());
		}
	}
	
	@Test
	public void testLegStoneAan_SerieZitVol() {
		Assertions.assertDoesNotThrow(()-> bestaandeSerie.addStone(new RummikubStone(Color.BLACK, 8)));
		Assertions.assertDoesNotThrow(()-> bestaandeSerie.addStone(new RummikubStone(Color.YELLOW, 8)));
		Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.addStone(new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE)));
	}
	
	@Test
	public void testNeemStoneWeg() {
		Stone redStone = new RummikubStone(Color.RED, 8);
		Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.addStone(redStone));
		bestaandeSerie.removeStone(redStone);
		Assertions.assertDoesNotThrow(() -> bestaandeSerie.addStone(redStone));
		
		Stone yellowStone = new RummikubStone(Color.YELLOW, 8);
		Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.removeStone(yellowStone));
	}
	
	@Test
	public void testVervangJoker_geldigeVervangStone() {
		Stone joker1 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		Stone joker2 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		
		bestaandeSerie.addStone(joker1);
		bestaandeSerie.addStone(joker2);
		
		Stone yellowStone = new RummikubStone(Color.YELLOW, 8);
		Stone blackStone = new RummikubStone(Color.BLACK, 8);
		
		Assertions.assertDoesNotThrow(() -> bestaandeSerie.replaceJoker(yellowStone));
		Assertions.assertDoesNotThrow(() -> bestaandeSerie.replaceJoker(blackStone));
		Assertions.assertDoesNotThrow(() -> bestaandeSerie.removeStone(yellowStone));
		Assertions.assertDoesNotThrow(() -> bestaandeSerie.removeStone(blackStone));
	}
	
	@Test
	public void testVervangJoker_geenJokerInSerie() {
		Stone blackStone = new RummikubStone(Color.BLACK, 8);
		Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.replaceJoker(blackStone));
	}
	
	@Test
	public void testVervangJoker_ongeldigeVervangStone() {
		Stone verkeerdeWaarde = new RummikubStone(Color.BLACK, 7);
		Stone verkeerdeKleur = new RummikubStone(Color.RED, 8);
		
		Stone joker1 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		Stone joker2 = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		
		bestaandeSerie.addStone(joker1);
		bestaandeSerie.addStone(joker2);
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.replaceJoker(verkeerdeKleur));
		Assertions.assertThrows(IllegalArgumentException.class, () -> bestaandeSerie.replaceJoker(verkeerdeWaarde));
	}
}
