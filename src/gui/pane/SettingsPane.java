package gui.pane;

import Utils.ColorConstants;
import Utils.Effects;
import application.Main;
import controller.GameController;
import gui.base.FormButton;
import gui.base.PrimarySlider;
import gui.base.PrimaryText;
import gui.base.VolumeMixerForm;
import io.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Slider;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SettingsPane extends VBox {
	public SettingsPane(Pane root) {
		this.prefWidthProperty().bind(root.widthProperty().multiply(1));
		this.prefHeightProperty().bind(root.heightProperty().multiply(1));

		this.setBackground(new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(10));
		this.setSpacing(30);
		this.setAlignment(Pos.CENTER);

		Text settingsText = new PrimaryText("SETTINGS", 80, true, ColorConstants.PRIMARY_COLOR);

		FormButton backToMenuButton = new FormButton("BACK TO MENU", 30, true, ColorConstants.PRIMARY_COLOR) {
			@Override
			public void handleMouseClicked() {
				GameController.goToMenu();
			}
		};

		VolumeMixerForm masterVolumeForm = new VolumeMixerForm("Master Volume") {

			@Override
			public void handleSetVolume() {
				SoundManager.setMasterVolume(this.getSliderValue());
			}
		};

		VolumeMixerForm soundEffectsForm = new VolumeMixerForm("Sound Effects") {

			@Override
			public void handleSetVolume() {
				SoundManager.setSoundEffectsVolume(this.getSliderValue());
			}
		};

		VolumeMixerForm backgroundMusicForm = new VolumeMixerForm("Background Music") {

			@Override
			public void handleSetVolume() {
				SoundManager.setBackgroundMusicVolume(this.getSliderValue());
			}
		};

		this.getChildren().addAll(settingsText, backToMenuButton, masterVolumeForm, soundEffectsForm,
				backgroundMusicForm);
	}
}
