package gui.base;

import Utils.ColorConstants;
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
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.text.Text;

public abstract class VolumeMixerForm extends HBox {
	private Slider VolumeSlider;

	public VolumeMixerForm(String text) {
		Region spacer = new Region();
		HBox.setHgrow(spacer, Priority.ALWAYS);
		this.setMaxWidth(800);
		this.setSpacing(20);
		this.setPadding(new Insets(10, 30, 10, 30));
		this.setBackground(new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null)));
		this.setBorder(new Border(new BorderStroke(ColorConstants.PRIMARY_COLOR, BorderStrokeStyle.SOLID,
				new CornerRadii(Integer.MAX_VALUE), BorderWidths.DEFAULT)));
		this.setAlignment(Pos.CENTER);
		Text volumeText = new PrimaryText(text, 30, true, ColorConstants.PRIMARY_COLOR);

		VolumeSlider = new PrimarySlider() {

			@Override
			public void handleOnMouseDraggedAndPressed() {
				handleSetVolume();
			}
		};
		this.getChildren().addAll(volumeText, spacer, VolumeSlider);

	}

	public abstract void handleSetVolume();
	public abstract void setMixer();

	public Slider getSlider() {
		return VolumeSlider;
	}

}
