package com.miquelvv.rummikub.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


class SteenTest {
	
	@ParameterizedTest
	@CsvSource({"0","14"})
	public void maakSteen_Exception(int waarde) {
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {new RummikubStone(Color.BLACK, waarde);});
	}
	
	@Test
	public void testJoker() {
		assertNotNull(new RummikubStone(Color.JOKER,RummikubStone.JOKER_VALUE));
	}
	
	@Test
	public void maakSteen() {
		assertNotNull(new RummikubStone(Color.BLACK,1));
	}
	
	@Test
	public void testSteenGelijk_dezelfdeSteen() {
		RummikubStone eerste = new RummikubStone(Color.BLUE, 8);
		RummikubStone tweede = new RummikubStone(Color.BLUE, 8);
		
		Assertions.assertEquals(eerste, tweede);
	}
	
	@Test
	public void testSteenGelijk_ongelijkeSteen() {
		RummikubStone eerste = new RummikubStone(Color.BLUE, 8);
		RummikubStone tweede = new RummikubStone(Color.BLACK, 8);
		RummikubStone derde = new RummikubStone(Color.BLUE, 10);
		
		Assertions.assertNotEquals(eerste, tweede);
		Assertions.assertNotEquals(eerste, derde);
	}
	
	@Test
	public void testJokerWaardeInRij_opJoker() {
		RummikubStone joker = new RummikubStone(Color.JOKER, RummikubStone.JOKER_VALUE);
		Assertions.assertEquals(RummikubStone.JOKER_VALUE, joker.getValue());
		
		joker.setJokerValueInRow(8);
		Assertions.assertEquals(8, joker.getValue());
	}
	
	@Test
	public void testJokerWaardeInRij_geenJoker() {
		RummikubStone geenJoker = new RummikubStone(Color.BLUE, 8);
		Assertions.assertThrows(IllegalStateException.class, () -> geenJoker.setJokerValueInRow(10));
	}
}
