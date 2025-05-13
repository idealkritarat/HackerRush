package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import gui.base.FormButton;
import gui.base.PrimaryText;
import gui.base.VolumeMixerForm;
import io.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SettingsPane extends VBox {

	private static VolumeMixerForm masterVolumeForm;
	private static VolumeMixerForm soundEffectsForm;
	private static VolumeMixerForm backgroundMusicForm;

	public SettingsPane(Pane root) {
		this.prefWidthProperty().bind(root.widthProperty().multiply(1));
		this.prefHeightProperty().bind(root.heightProperty().multiply(1));

		this.setBackground(new Background(
				new BackgroundFill(ColorConstants.BACKGROUND_COLOR.deriveColor(0, 1, 1, 0.9), null, null)));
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

		masterVolumeForm = new VolumeMixerForm("Master Volume") {

			@Override
			public void handleSetVolume() {
				SoundManager.setMasterVolume(this.getSlider().getValue());
			}

			@Override
			public void setMixer() {
				this.getSlider().setValue(SoundManager.getMasterVolume());

			}
		};

		soundEffectsForm = new VolumeMixerForm("Sound Effects") {

			@Override
			public void handleSetVolume() {
				SoundManager.setSoundEffectsVolume(this.getSlider().getValue());
			}

			@Override
			public void setMixer() {
				this.getSlider().setValue(SoundManager.getSoundEffectVolume());
			}
		};

		backgroundMusicForm = new VolumeMixerForm("Background Music") {

			@Override
			public void handleSetVolume() {
				SoundManager.setBackgroundMusicVolume(this.getSlider().getValue());
			}

			@Override
			public void setMixer() {
				this.getSlider().setValue(SoundManager.getBackgroundMusicVolume());
			}
		};
		
		

		this.getChildren().addAll(settingsText, backToMenuButton, masterVolumeForm, soundEffectsForm,
				backgroundMusicForm);
	}

	public static void setMixers() {
		masterVolumeForm.setMixer();
		soundEffectsForm.setMixer();
		backgroundMusicForm.setMixer();
	}
}
