package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import controller.MissionController;
import gui.base.FormButton;
import gui.base.PercentageBar;
import gui.base.PrimaryButton;
import gui.base.PrimaryText;
import gui.base.Updatable;
import io.SoundManager;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.effect.Glow;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import model.missions.TimeLimitedMission;
import service.MissionService;

public class HackPane extends VBox implements Updatable {

	private Text gameTitle;
	private Text timeLeft;
	private Text healthAmount;
	private PercentageBar healthBar;

	public HackPane() {
		Glow glow = new Glow();
		glow.setLevel(1);

		this.setBackground(new Background(new BackgroundFill(ColorConstants.PANEL_BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(20));
		this.setSpacing(30);
		this.setAlignment(Pos.CENTER);
		gameTitle = new PrimaryText("HACKER RUSH", 70, true, ColorConstants.PRIMARY_COLOR);

		timeLeft = new PrimaryText("Time: ", 22, true, Color.WHITE);

		healthAmount = new PrimaryText("HEALTH: 0/100", 22, true, Color.DARKRED);

		healthBar = new PercentageBar(Color.DARKRED);

		FormButton hackButton = new FormButton("ATTACK", 35, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				MissionController.hack();
			}
		};
		hackButton.setPadding(new Insets(20, 40, 20, 40));

		hackButton.setOnMousePressed(e -> {
			if (MissionController.getCurrentMission() != null) {
				hackButton.setScaleX(1.05);
				hackButton.setScaleY(1.05);
			}
		});

		hackButton.setOnMouseReleased(e -> {
			hackButton.setScaleX(1);
			hackButton.setScaleY(1);
		});

		FormButton dismissButton = new FormButton("DISMISS", 20, true, ColorConstants.SECONDARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				if (MissionController.getCurrentMission() != null) {
					MissionController.dismissMission();
					SoundManager.playRejectMissionSound();
				} else {
					SoundManager.playErrorSound();
				}

			}
		};
		dismissButton.setPadding(new Insets(20, 40, 20, 40));

		this.getChildren().addAll(gameTitle, timeLeft, healthAmount, healthBar, hackButton, dismissButton);

		update();
	}

	@Override
	public void update() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				if (GameController.isPaused())
					continue;
				try {
					Platform.runLater(() -> {
						if (MissionController.getCurrentMission() != null) {
							if (MissionController.getCurrentMission() instanceof TimeLimitedMission) {
								timeLeft.setText("Time: " + String.format("%.2f",
										((TimeLimitedMission) MissionController.getCurrentMission()).getTimeLeft()));
							} else {
								timeLeft.setText("");
							}
							healthAmount.setText("HEALTH: "
									+ String.format("%.2f", MissionController.getCurrentMission().getHealth()) + "/"
									+ String.format("%.2f", MissionController.getCurrentMission().getMaxHealth()));
							healthBar.getFillBar().setPrefWidth(
									healthBar.getWidth() * MissionController.getCurrentMission().getHealthPercentage());
						} else {
							timeLeft.setText("");
							healthAmount.setText("YOU ARE NOT IN A MISSION.");
							healthBar.getFillBar().setPrefWidth(0);
						}
					});
					Thread.sleep(20);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		thread.setDaemon(true);
		thread.start();

	}

	public Text getGameTitle() {
		return gameTitle;
	}

}
