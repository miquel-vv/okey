package com.miquelvv.rummikub.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class PotTest {
	private Pot pot;
	
	@BeforeEach
	public void before() {
		pot = new Pot();	
	}

	@Test
	
	void makePotTestAantalStenen_106() {
		pot.getStones().size();
		Assertions.assertEquals(106,pot.getStones().size());
	}
	
	@Test	
	void geefStarthandCheckAantal() {
		Assertions.assertEquals(14,pot.dealFirstHand().size());
	}
	
	@Test	
	void neemSteen() {
		Stone stone  = pot.takeStone();
		assertNotNull(stone);
	}
}
