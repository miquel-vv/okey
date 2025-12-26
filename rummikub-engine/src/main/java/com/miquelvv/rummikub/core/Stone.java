package com.miquelvv.rummikub.core;

import java.io.Serializable;

public interface Stone extends Serializable {
	Color getColor();
	int getValue();
	boolean isJoker();
	boolean isPlayed();
}
