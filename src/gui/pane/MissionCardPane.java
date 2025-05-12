package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import controller.MissionController;
import gui.base.FormButton;
import gui.base.PrimaryText;
import io.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import model.Mission;

public class MissionCardPane extends VBox {

	Mission mission;

	public MissionCardPane(Mission mission) {
		this.mission = mission;
		this.setBackground(new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR, null, null)));
		this.setAlignment(Pos.TOP_LEFT);
		this.setPadding(new Insets(15));
		this.setSpacing(10);

		Text titleText = new PrimaryText(mission.getTitle(), 15, true, ColorConstants.PRIMARY_COLOR);
		this.getChildren().add(titleText);

		Text descriptionText = new PrimaryText(mission.getDescription(), 12, false, ColorConstants.PRIMARY_COLOR);
		descriptionText.setWrappingWidth(300);
		this.getChildren().add(descriptionText);
		

		Text priceText = new PrimaryText("$ " + Double.toString(mission.getMoneyReward()), 12, false,
				ColorConstants.PRIMARY_COLOR);
		this.getChildren().add(priceText);

		Text experiencePointText = new PrimaryText("Exp. " + Double.toString(mission.getExperienceReward()), 12, false,
				ColorConstants.PRIMARY_COLOR);
		this.getChildren().add(experiencePointText);

		HBox form = new HBox();
		form.setSpacing(20);

		FormButton acceptButton = new FormButton("ACCEPT", 13, true, ColorConstants.PRIMARY_COLOR) {
			@Override
			public void handleMouseClicked() {
				handleAccept();
			}
		};
		acceptButton.setPrefWidth(Integer.MAX_VALUE);

		FormButton rejectButton = new FormButton("REJECT", 13, true, Color.RED) {
			@Override
			public void handleMouseClicked() {
				handleReject();
			}
		};
		rejectButton.setPrefWidth(Integer.MAX_VALUE);

		form.getChildren().addAll(acceptButton, rejectButton);
		this.getChildren().add(form);
	}

	
	private void handleReject() {
		SoundManager.playRejectMissionSound();
		MissionController.rejectMission(mission);
		GameController.getGamePane().getMissionPane().getChildren().remove(this);
	}
	
	private void handleAccept() {
		if(MissionController.getCurrentMission() != null) {
			SoundManager.playErrorSound();
			return;
		}
		SoundManager.playAcceptMissionSound();
		MissionController.acceptMission(mission);
		GameController.getGamePane().getMissionPane().getChildren().remove(this);
	}

}
