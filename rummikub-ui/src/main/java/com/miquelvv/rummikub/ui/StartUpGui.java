package com.miquelvv.rummikub.ui;

import com.miquelvv.rummikub.service.GameController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StartUpGui extends Application {
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		
		GameController dc = new GameController();
		
		Scene scene = new Scene(new StartScreen(dc), 600, 400);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Rummikub 101");
		
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);

	}

}
