package gui.base;

import Utils.ColorConstants;
import javafx.geometry.Insets;
import javafx.scene.effect.Glow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class PercentageBar extends HBox{
	
	private Pane fillBar;
	private Color color;
	
	public PercentageBar(Color color) {
		Glow glow = new Glow(); 
		glow.setLevel(1);
		this.color = color;
		this.setBackground(new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR,null,null)));
		this.setBorder(new Border(new BorderStroke(color, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
		this.setPrefHeight(30);
		this.setPadding(new Insets(2));
		this.setEffect(glow);
		
		fillBar = new Pane();
		fillBar.setBackground(new Background(new BackgroundFill(color, null, null)));
		fillBar.setPrefHeight(10);
		
		this.getChildren().add(fillBar);
	}
	
	public Color getColor() {
		return color;
	}

	public Pane getFillBar() {
		return fillBar;
	}
	
}
