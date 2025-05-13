package controller;

import Utils.ColorConstants;
import gui.pane.GamePane;
import gui.pane.InGameSettingsPane;
import gui.pane.MenuPane;
import gui.pane.SettingsPane;
import io.SoundManager;
import javafx.scene.ImageCursor;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import model.Player;

public class GameController {
	private static final Player PLAYER = new Player();
	private static VBox root;
	private static Scene scene;
	private static GamePane gamePane;
	private static MenuPane menuPane;
	private static SettingsPane settingsPane;
	private static InGameSettingsPane inGameSettingsPane;
	private static boolean isGameEnded;
	private static boolean paused;

	public static void start() {
		root = new VBox();
		scene = new Scene(root, 1680 , 900);
		isGameEnded = true;
		paused = false;
		
		// Background
		Background background;
		try {
		    Image backgroundImage = new Image("/images/background.gif");

		    if (backgroundImage.isError()) {
		        throw new Exception("Image failed to load.");
		    }

		    BackgroundSize backgroundSize = new BackgroundSize(
		            BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false);
		    BackgroundImage bgImage = new BackgroundImage(
		            backgroundImage,
		            BackgroundRepeat.REPEAT,
		            BackgroundRepeat.REPEAT,
		            BackgroundPosition.CENTER,
		            backgroundSize);

		    background = new Background(bgImage);

		} catch (Exception e) {
		    background = new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null));
		}
        root.setBackground(background);

		menuPane = new MenuPane(root);
		settingsPane = new SettingsPane(root);
		inGameSettingsPane = new InGameSettingsPane(root);

		root.getChildren().add(menuPane);
		
		SoundManager.playBackgroundMusic();
		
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
	}
	
	public static void goToMenu() {
		root.getChildren().remove(settingsPane);
		root.getChildren().add(menuPane);
	}
	
	public static void goToSettings() {
		root.getChildren().remove(menuPane);
		root.getChildren().add(settingsPane);
	}

	public static void pause() {
		root.getChildren().remove(gamePane);
		root.getChildren().add(inGameSettingsPane);
		paused = true;
	}

	public static void resume() {
		root.getChildren().remove(inGameSettingsPane);
		root.getChildren().add(gamePane);
		paused = false;
	}

	public static Scene getScene() {
		return scene;
	}

	public static boolean isGameEnded() {
		return isGameEnded;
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

	// is Paused
	public static boolean isPaused() {
		return paused;
	}
	
	// Root
	public static VBox getRoot() {
		return root;
	}

	// Settings
	public static SettingsPane getSettingsPane() {
		return settingsPane;
	}

	public static InGameSettingsPane getInGameSettingsPane() {
		return inGameSettingsPane;
	}
	
	

	
	
	

}