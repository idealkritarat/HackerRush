package gui.pane;

import Utils.ColorConstants;
import gui.base.PrimaryText;
import gui.base.Updatable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class InterruptionPane extends VBox{
	public InterruptionPane() {
		this.setBackground(new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR,null,null)));
		this.setAlignment(Pos.CENTER);
		this.setPadding(new Insets(10));
		this.setSpacing(10);
		
		Text interruptionTitle = new PrimaryText ("INTERRUPTION", 16, true, ColorConstants.PRIMARY_COLOR);
		this.getChildren().add(interruptionTitle);
	}
	
	
}
