package gui.pane;

import Utils.ColorConstants;
import Utils.Effects;
import controller.GameController;
import gui.base.PercentageBar;
import gui.base.PrimaryText;
import gui.base.Updatable;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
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
		experienceBar.setBorder(new Border(new BorderStroke(ColorConstants.PRIMARY_COLOR, BorderStrokeStyle.SOLID,
				new CornerRadii(Integer.MAX_VALUE), BorderWidths.DEFAULT)));
		experienceBar.getFillBar().setBackground(new Background(
				new BackgroundFill(ColorConstants.PRIMARY_COLOR, new CornerRadii(Integer.MAX_VALUE), null)));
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

	public void playLevelUpAnimation() {
		Effects.shakeAndFlashText(levelTitle);
		Effects.shakeAndFlashText(levelAmount);
	}

	public PercentageBar getExperienceBar() {
		return experienceBar;
	}

}
