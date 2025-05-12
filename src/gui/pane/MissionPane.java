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
import model.Mission;
import service.MissionService;

public class MissionPane extends VBox {

	private Text missionTimeText;

	public MissionPane() {
		this.setBackground(new Background(new BackgroundFill(ColorConstants.PANEL_BACKGROUND_COLOR, null, null)));
		this.setPadding(new Insets(20, 0, 20, 0));
		this.setSpacing(10);
		this.setAlignment(Pos.TOP_CENTER);

		Text missionTitle = new PrimaryText("MISSIONS", 16, true, ColorConstants.PRIMARY_COLOR);

		missionTimeText = new PrimaryText("NEXT MISSION IN: 0", 15, true, ColorConstants.PRIMARY_COLOR);

		this.getChildren().addAll(missionTitle, missionTimeText);
	}

	public Text getMissionTimeText() {
		return missionTimeText;
	}

	public void addMission(Mission mission) {
		this.getChildren().add(new MissionCardPane(mission));
	}

}
