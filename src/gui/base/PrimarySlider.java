package gui.base;

import Utils.ColorConstants;
import io.SoundManager;
import javafx.geometry.Insets;
import javafx.scene.control.Slider;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;

public abstract class PrimarySlider extends Slider {
	public PrimarySlider() {
		super(0,1,1);
		this.setPrefWidth(350);
		
		this.setPadding(new Insets(10));
		
		this.setBorder(new Border(new BorderStroke(ColorConstants.PRIMARY_COLOR, BorderStrokeStyle.SOLID,
				new CornerRadii(5), BorderWidths.DEFAULT)));
		
		this.setBackground(new Background(new BackgroundFill(ColorConstants.BACKGROUND_COLOR, null, null)));
		
		this.setOnMouseDragged(e -> {
			handleOnMouseDraggedAndPressed();
		});

		this.setOnMousePressed(e -> {
			handleOnMouseDraggedAndPressed();
		});
	}

	public abstract void handleOnMouseDraggedAndPressed();
	
	
}
