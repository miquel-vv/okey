package com.miquelvv.rummikub.core;

public class Score {
	
	Player winner;
	int score;
	
	public Score(Player winner) {
		this.winner = winner;
	}
	
	public void setScore(int score) {
		this.score = score;
	}

}
