package gui.pane;

import Utils.ColorConstants;
import application.Main;
import controller.GameController;
import gui.base.FormButton;
import gui.base.PrimaryText;
import io.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class MenuPane extends VBox {
	public MenuPane(Pane root) {

		this.prefWidthProperty().bind(root.widthProperty().multiply(1));
		this.prefHeightProperty().bind(root.heightProperty().multiply(1));

		this.setBackground(new Background(
				new BackgroundFill(ColorConstants.BACKGROUND_COLOR.deriveColor(0, 1, 1, 0.8), null, null)));
		this.setPadding(new Insets(10));
		this.setSpacing(30);
		this.setAlignment(Pos.CENTER);

		Text gameTitle = new PrimaryText("HACKER RUSH", 100, true, ColorConstants.PRIMARY_COLOR);

		FormButton startButton = new FormButton("PLAY", 30, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				SoundManager.playClickSound();
				GameController.play();
			}

		};

		startButton.setPrefWidth(300);

		FormButton settingsButton = new FormButton("SETTINGS", 30, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				GameController.goToSettings();
				SettingsPane.setMixers();
				SoundManager.playClickSound();
			}

		};
		settingsButton.setPrefWidth(300);

		FormButton leaveButton = new FormButton("LEAVE", 30, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				SoundManager.playClickSound();
				Main.closeWindow();
				GameController.pause();
			}

		};
		leaveButton.setPrefWidth(300);

		this.getChildren().addAll(gameTitle, startButton, settingsButton, leaveButton);
	}
}
