package gui.base;

import Utils.ColorConstants;
import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class NavigationBar extends VBox {
	public NavigationBar(Pane parent, double widthPercentage) {
		this.prefWidthProperty().bind(parent.widthProperty().multiply(widthPercentage));
		this.setBackground(new Background(new BackgroundFill(ColorConstants.PANEL_BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(10));
		this.setSpacing(10);
	}
}
