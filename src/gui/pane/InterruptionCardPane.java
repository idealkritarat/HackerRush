package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import controller.InterruptionController;
import controller.MissionController;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import model.Interruption;
import gui.base.PrimaryText;
import gui.base.Updatable;
import io.SoundManager;

public class InterruptionCardPane extends VBox implements Updatable{
	
	private Interruption interruption;

	public InterruptionCardPane(Interruption interruption) {
		this.interruption = interruption;
		this.setBorder(new Border(new BorderStroke(ColorConstants.SECONDARY_COLOR, BorderStrokeStyle.SOLID, new CornerRadii(3), new BorderWidths(2))));
		this.setAlignment(Pos.CENTER);
		this.setPadding(new Insets(10));
		this.setSpacing(10);
		Text titleText = new PrimaryText("ALERT!", 16, true, ColorConstants.SECONDARY_COLOR);

		Text givenWordText = new PrimaryText("PLEASE TYPE \"" + interruption.getKeyWord() + "\"", 13, false, ColorConstants.SECONDARY_COLOR);

		TextField textField = new TextField();
		textField.setPrefHeight(30);
		textField.setFont(Font.font("Verdana", null, null, 13));
		textField.setBackground(new Background(new BackgroundFill(ColorConstants.PANEL_BACKGROUND_COLOR, null, null)));
		textField.setStyle("-fx-text-fill: white;");

		textField.setOnAction(e -> {
			if (interruption.getKeyWord().equals(textField.getText())) {
				InterruptionController.killCurrentInterruption();
			} else {
				SoundManager.playErrorSound();
			}
		});

		this.getChildren().addAll(titleText, givenWordText, textField);
		update();
	}

	public Interruption getInterruption() {
		return interruption;
	}
	
	@Override
	public void update() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				if (GameController.isPaused())
					continue;
				try {
					if(InterruptionController.getCurrentInterruption() == null) {
						Platform.runLater(() -> {							
							InterruptionController.getInterruptionPane().getChildren().remove(this);
						});
						break;
					}
					Thread.sleep(50);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		thread.setDaemon(true);
		thread.start();
	}
	
	
	
	
	

}
