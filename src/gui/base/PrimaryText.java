package gui.base;

import Utils.Effects;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class PrimaryText extends Text {
	public PrimaryText(String text, int fontSize, boolean isBold, Color color) {
		this.setText(text);
		this.setFont(Font.font("Verdana", isBold ? FontWeight.BOLD : null, null, fontSize));
		this.setFill(color);
		this.setEffect(Effects.GLOW);
	}
}
