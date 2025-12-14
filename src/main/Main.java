package main;

import javafx.application.Application;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class Main extends Application {

	@Override
	public void start(Stage primaryStage) throws Exception {
		GamePane1 canvas = new GamePane1();
		StackPane root = new StackPane();
		Scene scene = new Scene(root, canvas.SCREEN_WIDTH, canvas.SCREEN_HEIGHT);

		primaryStage.setScene(scene);
		primaryStage.setTitle("Santa's Adventure");

		root.getChildren().add(canvas);
		canvas.requestFocus();
		canvas.setUpGame();
		canvas.startGameThread();

		primaryStage.setResizable(false);
		primaryStage.sizeToScene();
		primaryStage.show();

		primaryStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
			
			@Override
			public void handle(WindowEvent e) {
				Platform.exit();
				System.exit(0);
			}
		});
	}

	public static void main(String[] args) {
		launch(args);
	}

}