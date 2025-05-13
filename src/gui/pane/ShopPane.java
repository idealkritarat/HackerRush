package gui.pane;

import Utils.ColorConstants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.TilePane;

public class ShopPane extends TilePane {
	public ShopPane() {
		this.setBackground(new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(10));
		this.setHgap(10);
		this.setVgap(10);
		this.setAlignment(Pos.CENTER);
	}
}
