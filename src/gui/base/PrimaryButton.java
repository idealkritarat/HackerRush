package gui.base;

import java.net.URL;

import Utils.ColorConstants;
import Utils.Effects;
import io.SoundManager;
import javafx.animation.ScaleTransition;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public abstract class PrimaryButton extends Button {
	private final ScaleTransition HOVER_IN_TRANSITION;
	private final ScaleTransition HOVER_OUT_TRANSITION;

	public PrimaryButton(String text, int fontSize, boolean isBold) {
		this.setText(text);
		this.setTextFill(ColorConstants.PRIMARY_COLOR);
		this.setBackground(new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null)));
		this.setFont(Font.font("Verdana", isBold ? FontWeight.BOLD : null, null, fontSize));
		this.setBorder(new Border(new BorderStroke(ColorConstants.PRIMARY_COLOR, BorderStrokeStyle.SOLID,
				CornerRadii.EMPTY, BorderWidths.DEFAULT)));
		this.setEffect(Effects.GLOW);

		HOVER_IN_TRANSITION = createScaleTransition(1.0, 1.1, Duration.millis(200));
		HOVER_OUT_TRANSITION = createScaleTransition(1.1, 1.0, Duration.millis(300));

		this.setOnMouseClicked(e -> handleMouseClicked());
		this.setOnMouseEntered(e -> handleMouseEntered());
		this.setOnMouseExited(e -> handleMouseExited());

	}

	public abstract void handleMouseClicked();

	private void handleMouseEntered() {
		SoundManager.playButtonHoverSound();
		HOVER_OUT_TRANSITION.stop();
		HOVER_IN_TRANSITION.play();
	}

	private void handleMouseExited() {
		HOVER_IN_TRANSITION.stop();
		HOVER_OUT_TRANSITION.play();
	}

	private ScaleTransition createScaleTransition(double from, double to, Duration duration) {
		ScaleTransition st = new ScaleTransition(duration, this);
		st.setFromX(from);
		st.setFromY(from);
		st.setToX(to);
		st.setToY(to);
		st.setCycleCount(1);
		st.setAutoReverse(false);
		return st;
	}
}
