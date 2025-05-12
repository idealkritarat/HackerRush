package controller;

import gui.pane.GamePane;
import gui.pane.MenuPane;
import io.SoundManager;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import model.Player;

public class GameController {
	private static final Player PLAYER = new Player();
	private static VBox root;
	private static Scene scene;
	private static GamePane gamePane;
	private static MenuPane menuPane;
	private static boolean isGameEnded;
	private static boolean paused;

	public static void start() {
		root = new VBox();
		scene = new Scene(root, 1680 , 900);
		isGameEnded = true;
		paused = false;

		menuPane = new MenuPane(root);

		root.getChildren().add(menuPane);
		
		SoundManager.playBackgroundMusic();
		SoundManager.setGlobalVolume(0.5);
		
	}

	public static void newGame() {
		PLAYER.reset();
	}

	public static void play() {
		isGameEnded = false;
		gamePane = new GamePane(root);
		newGame();
		MissionController.setup(gamePane.getMissionPane());
		ShopController.setup(gamePane.getUpgradePane());
		InterruptionController.setup(gamePane.getInterruptionPane());
		root.getChildren().remove(menuPane);
		root.getChildren().add(gamePane);
		update();
	}

	public static void pause() {
		paused = true;
	}

	public static void resume() {
		paused = false;
	}

	public static Scene getScene() {
		return scene;
	}

	public static boolean isGameEnded() {
		return isGameEnded;
	}

	private static void update() {
		Thread thread = new Thread(() -> {
			while (!isGameEnded()) {
				if (paused)
					continue;
				try {

					Thread.sleep(20);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		thread.setDaemon(true);
		thread.start();

	}

	// Player
	public static Player getPlayer() {
		return PLAYER;
	}

	// Panes
	public static GamePane getGamePane() {
		return gamePane;
	}

	public static MenuPane getMenuPane() {
		return menuPane;
	}

	// Pause
	public static boolean isPaused() {
		return paused;
	}

}