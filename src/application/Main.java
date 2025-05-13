package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.event.EventHandler;
import javafx.application.Platform;
import controller.GameController;

public class Main extends Application {
	private static Stage primaryStage;

	@Override
	public void start(Stage primaryStage) {
		GameController.start();
		Main.primaryStage = primaryStage;
		primaryStage.setScene(GameController.getScene());
		primaryStage.setTitle("HACKER RUSH");
		primaryStage.setMinHeight(900);
		primaryStage.setMinWidth(1680);
		primaryStage.setResizable(false);
		primaryStage.show();
		primaryStage.setOnCloseRequest(new EventHandler<WindowEvent>() {
			@Override
			public void handle(WindowEvent e) {
				Platform.exit();
				System.exit(0);
			}
		});

	}

	public static void closeWindow() {
		primaryStage.close();
	}

	public static void main(String[] args) {
		launch(args);
	}
}