package gui.base;

import java.net.URL;

import Utils.ColorConstants;
import Utils.Effects;
import controller.GameController;
import io.SoundManager;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public abstract class FormButton extends Button {

	Color color;

	public FormButton(String text, int fontSize, boolean isBold, Color color) {
		this.color = color;
		this.setText(text);
		this.setTextFill(color);
		this.setBackground(new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null)));
		this.setFont(Font.font("Verdana", isBold ? FontWeight.BOLD : null, null, fontSize));
		this.setBorder(
				new Border(new BorderStroke(color, BorderStrokeStyle.SOLID, new CornerRadii(5), BorderWidths.DEFAULT)));
		this.setEffect(Effects.GLOW);
		this.setOnMouseClicked(e -> handleMouseClicked());
		this.setOnMouseEntered(e -> handleMouseEntered());
		this.setOnMouseExited(e -> handleMouseExited());
	}

	public abstract void handleMouseClicked();

	private void handleMouseEntered() {
		SoundManager.playButtonHoverSound();
		this.setBackground(new Background(new BackgroundFill(color, new CornerRadii(5), null)));
		this.setTextFill(ColorConstants.BACKGROUND_COLOR);
		GameController.getScene().setCursor(Cursor.HAND);
	}

	private void handleMouseExited() {
		this.setBackground(
				new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR, new CornerRadii(5), null)));
		this.setTextFill(color);
		GameController.getScene().setCursor(Cursor.DEFAULT);
	}

}
