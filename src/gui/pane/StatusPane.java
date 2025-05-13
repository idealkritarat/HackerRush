package gui.pane;


import Utils.ColorConstants;
import controller.GameController;
import gui.base.FormButton;
import gui.base.PrimaryText;
import gui.base.Updatable;
import io.SoundManager;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class StatusPane extends HBox implements Updatable {
	PrimaryText damage;
	PrimaryText balance;

	public StatusPane() {
		this.setBackground(new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR, null, null)));
		Region spacer = new Region();
		HBox.setHgrow(spacer, Priority.ALWAYS);
		this.setAlignment(Pos.CENTER);
		this.setPadding(new Insets(10));
		this.setSpacing(10);

		HBox leftNavigation = new HBox();
		
		FormButton settingsButton = new FormButton("", 15, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				GameController.pause();
				SoundManager.playClickSound();
				InGameSettingsPane.setMixers();
			}

		};
		settingsButton.setPadding(new Insets(5));
		try {
			Image settingsImage = new Image("/images/settings.png");
			ImageView settingsView = new ImageView(settingsImage);
			settingsView.setFitWidth(24);
			settingsView.setFitHeight(24);
			settingsButton.setGraphic(settingsView);
		} catch (Exception e) {
			settingsButton.setText("SETTINGS");
		}
		leftNavigation.getChildren().add(settingsButton);

		VBox rightNavigation = new VBox();
		rightNavigation.setAlignment(Pos.CENTER_RIGHT);
		damage = new PrimaryText("DAMAGE: ", 15, false, ColorConstants.PRIMARY_COLOR);
		damage.prefWidth(Double.MAX_VALUE);

		balance = new PrimaryText("$ 0", 15, false, ColorConstants.PRIMARY_COLOR);
		balance.prefWidth(Double.MAX_VALUE);

		rightNavigation.getChildren().addAll(damage, balance);
		this.getChildren().addAll(leftNavigation, spacer, rightNavigation);
		update();
	}

	@Override
	public void update() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				try {
					if (!GameController.isPaused()) {
						Platform.runLater(() -> {
							damage.setText("DAMAGE: " + String.format("%.2f", GameController.getPlayer().getDamage()));
							balance.setText("$ " + String.format("%.2f", GameController.getPlayer().getMoney()));
						});
					}
					Thread.sleep(20);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		thread.setDaemon(true);
		thread.start();

	}

}
