package gui.pane;

import Utils.ColorConstants;
import controller.MissionController;
import gui.base.NavigationBar;
import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class GamePane extends HBox {
	private StatusPane statusPane;
	private ShopPane upgradePane;
	private InterruptionPane interruptionPane;
	private HackPane hackPane;
	private MissionPane missionPane;
	private LevelPane levelPane;

	public GamePane(Pane root) {
		this.prefWidthProperty().bind(root.widthProperty().multiply(1));
		this.prefHeightProperty().bind(root.heightProperty().multiply(1));

		this.setBackground(new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(10));
		this.setSpacing(10);

		// Left
		VBox leftNavigationBar = new NavigationBar(this, 0.25);

		// StatusPane
		statusPane = new StatusPane();
		statusPane.prefHeightProperty().bind(leftNavigationBar.heightProperty().multiply(0.2));

		// UpgradePane
		upgradePane = new ShopPane();
		upgradePane.prefHeightProperty().bind(leftNavigationBar.heightProperty().multiply(0.4));

		// InterruptioPane
		interruptionPane = new InterruptionPane();
		interruptionPane.prefHeightProperty().bind(leftNavigationBar.heightProperty().multiply(0.4));

//		InterruptionController.setup(interruptionPane);
		leftNavigationBar.getChildren().addAll(statusPane, upgradePane, interruptionPane);

		// Center
		hackPane = new HackPane();
		hackPane.prefWidthProperty().bind(this.widthProperty().multiply(0.5));
		
		// Right
		VBox rightNavigationBar = new NavigationBar(this, 0.25);

		// MissionPane
		missionPane = new MissionPane();
		missionPane.prefHeightProperty().bind(rightNavigationBar.heightProperty().multiply(0.8));
//		MissionController.setup(missionPane);

		// LevelPane
		levelPane = new LevelPane();
		levelPane.prefHeightProperty().bind(rightNavigationBar.heightProperty().multiply(0.2));
		rightNavigationBar.getChildren().addAll(missionPane, levelPane);

		this.getChildren().addAll(leftNavigationBar, hackPane, rightNavigationBar);
	}

	public StatusPane getStatusPane() {
		return statusPane;
	}

	public ShopPane getUpgradePane() {
		return upgradePane;
	}

	public InterruptionPane getInterruptionPane() {
		return interruptionPane;
	}

	public HackPane getHackPane() {
		return hackPane;
	}

	public MissionPane getMissionPane() {
		return missionPane;
	}

	public LevelPane getLevelPane() {
		return levelPane;
	}

}
