package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import controller.MissionController;
import gui.base.FormButton;
import gui.base.PrimaryButton;
import gui.base.PrimaryText;
import gui.base.Updatable;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import model.Upgrade;

public class UpgradeCardPane extends VBox implements Updatable {

	private Upgrade upgrade;
	private Text priceTag;
	private Text currentValue;
	private Text nextValue;

	public UpgradeCardPane(Upgrade upgrade) {
		super();
		this.upgrade = upgrade;
		this.setAlignment(Pos.CENTER);
		this.setBorder(new Border(new BorderStroke(ColorConstants.PRIMARY_COLOR, BorderStrokeStyle.SOLID,
				new CornerRadii(8), BorderWidths.DEFAULT)));
		this.setPadding(new Insets(10));
		this.setSpacing(10);

		PrimaryText upgradeName = new PrimaryText(upgrade.getName(), 14, true, ColorConstants.PRIMARY_COLOR);

		priceTag = new PrimaryText(String.format("%.2f", upgrade.getPrice()) + "$", 13, false, ColorConstants.PRIMARY_COLOR);

		FormButton buyButton = new FormButton("Buy", 13, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				upgrade.purchase();
			}
		};
		buyButton.setPadding(new Insets(5, 20, 5, 20));

		this.getChildren().addAll(upgradeName, priceTag, buyButton);
		HBox Values = new HBox();
		Values.setAlignment(Pos.CENTER);
		Values.setSpacing(5);

		currentValue = new PrimaryText("", 12, true, ColorConstants.PRIMARY_COLOR);
		nextValue = new PrimaryText("", 12, false, Color.rgb(80, 80, 80));

		Values.getChildren().addAll(currentValue, nextValue);
		this.getChildren().add(Values);
		update();
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				if (GameController.isPaused())
					continue;
				try {
					Platform.runLater(() -> {
						priceTag.setText(String.format("%.2f", upgrade.getPrice()) + "$");
						currentValue.setText("x" + String.format("%.2f", upgrade.getMultiplier()));
						nextValue.setText(">>>" + String.format("%.2f", upgrade.getNextLevelMultiplier()));

					});
					Thread.sleep(20);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		thread.setDaemon(true);
		thread.start();
	}

}
