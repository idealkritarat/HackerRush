package Utils;

import gui.base.PercentageBar;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.ParallelTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.effect.Glow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class Effects {
	public static final Glow GLOW = new Glow(0.7);

	public static void shakeAndFlashText(Text text) {
		TranslateTransition shake = new TranslateTransition(Duration.millis(50), text);
		shake.setFromX(-4);
		shake.setToX(4);
		shake.setCycleCount(6);
		shake.setAutoReverse(true);

		Color originalColor = (Color) text.getFill();
		Timeline flash = new Timeline(new KeyFrame(Duration.ZERO, new KeyValue(text.fillProperty(), Color.WHITE)),
				new KeyFrame(Duration.millis(150), new KeyValue(text.fillProperty(), originalColor)));

		ParallelTransition effect = new ParallelTransition(shake, flash);
		effect.play();
	}

	public static void shakeAndFlashPercentageBar(PercentageBar percentageBar) {
		// Shake animation
		TranslateTransition shake = new TranslateTransition(Duration.millis(50), percentageBar);
		shake.setFromX(-4);
		shake.setToX(4);
		shake.setCycleCount(6);
		shake.setAutoReverse(true);

		// Save original styles
		Color originalColor = percentageBar.getColor();

		// Flash animation
		Timeline flash = new Timeline(new KeyFrame(Duration.ZERO, e -> {
			// Change border to white
			percentageBar.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID,
					new CornerRadii(Integer.MAX_VALUE), BorderWidths.DEFAULT)));
			// Change fill bar background to white
			percentageBar.getFillBar().setBackground(
					new Background(new BackgroundFill(Color.WHITE, new CornerRadii(Integer.MAX_VALUE), null)));
		}), new KeyFrame(Duration.millis(150), e -> {
			// Restore border color
			percentageBar.setBorder(new Border(new BorderStroke(originalColor, BorderStrokeStyle.SOLID,
					new CornerRadii(Integer.MAX_VALUE), BorderWidths.DEFAULT)));
			// Restore fill bar background
			percentageBar.getFillBar().setBackground(
					new Background(new BackgroundFill(originalColor, new CornerRadii(Integer.MAX_VALUE), null)));
		}));

		// Play both animations together
		ParallelTransition effect = new ParallelTransition(shake, flash);
		effect.play();
	}

}
