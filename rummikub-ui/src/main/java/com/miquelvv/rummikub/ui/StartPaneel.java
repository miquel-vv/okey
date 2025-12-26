package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;

import com.miquelvv.rummikub.service.GameController;
import javafx.scene.layout.GridPane;
import com.miquelvv.rummikub.i18n.I18N;

public abstract class StartPaneel extends GridPane {
	protected GameController dc;
	protected I18N i18n;
	
	public StartPaneel(GameController dc) {
		this.dc = dc;
		this.i18n = I18N.getInstance();
	}
	
	protected abstract void buildGui() throws URISyntaxException;
}
