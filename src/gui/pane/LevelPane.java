package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import gui.base.PercentageBar;
import gui.base.PrimaryText;
import gui.base.Updatable;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class LevelPane extends VBox implements Updatable {

	private PercentageBar experienceBar;
	private Text levelTitle;
	private Text levelAmount;

	public LevelPane() {
		this.setBackground(new Background(new BackgroundFill(ColorConstants.PANEL_BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(20));
		this.setSpacing(10);
		this.setAlignment(Pos.CENTER);

		levelTitle = new PrimaryText("LEVEL", 16, true, ColorConstants.PRIMARY_COLOR);

		levelAmount = new PrimaryText("0/100", 13, false, ColorConstants.PRIMARY_COLOR);

		experienceBar = new PercentageBar(ColorConstants.PRIMARY_COLOR);

		this.getChildren().addAll(levelTitle, levelAmount, experienceBar);
		update();
	}

	@Override
	public void update() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				try {
					if (!GameController.isPaused()) {
						Platform.runLater(() -> {
							levelTitle.setText("LEVEL " + Integer.toString(GameController.getPlayer().getLevel()));
							levelAmount.setText(String.format("%d", GameController.getPlayer().getExperience()) + "/"
									+ String.format("%d", GameController.getPlayer().getMaxExperience()));
							experienceBar.getFillBar().setPrefWidth(
									experienceBar.getWidth() * GameController.getPlayer().getExperiencePercentage());
						});
					}
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}

			}
		});

		thread.setDaemon(true);
		thread.start();
	}
}
