package com.miquelvv.rummikub.ui;

import com.miquelvv.rummikub.core.Stone;
import javafx.event.EventHandler;
import javafx.scene.input.DataFormat;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;

public interface StoneViewContainer {
	
	default void setDragAndDropEvents() {
		this.setOnDragOver(e -> {
	        if (e.getDragboard().hasImage()) {
	            e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
	        }
	        e.consume();
		});
		
		this.setOnDragDropped(e -> {
			Dragboard db = e.getDragboard();
	        boolean success = false;
	        if (db.hasImage()) {
	            StoneView steen = new StoneView((Stone) db.getContent(DataFormat.lookupMimeType("steen")));
	            double x = e.getSceneX();
	            double y = e.getSceneY();
	            this.addStone(steen, x, y);
	            success = true;
	        }
	        e.setDropCompleted(success);
	        
	        e.consume();
		});
	};
	
	public void addStone(StoneView steen, double x, double y);
	public void setOnDragOver(EventHandler<? super DragEvent> value);
	public void setOnDragDropped(EventHandler<? super DragEvent> value);
	public void removeStoneView(StoneView steen);
}
