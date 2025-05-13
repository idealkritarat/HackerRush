package Utils;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.ParallelTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.effect.Glow;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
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
	    Timeline flash = new Timeline(
	        new KeyFrame(Duration.ZERO, new KeyValue(text.fillProperty(), Color.WHITE)),
	        new KeyFrame(Duration.millis(150), new KeyValue(text.fillProperty(), originalColor))
	    );

	    ParallelTransition effect = new ParallelTransition(shake, flash);
	    effect.play();
	}

}
