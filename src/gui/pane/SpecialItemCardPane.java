package gui.pane;

import Utils.ColorConstants;
import controller.GameController;
import gui.base.FormButton;
import gui.base.PrimaryText;
import gui.base.Updatable;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import model.Item;

public class SpecialItemCardPane extends VBox implements Updatable {

	private Item item;
	private Text priceTag;
	PrimaryText itemName;

	public SpecialItemCardPane(Item item) {
		super();
		this.item = item;
		this.setAlignment(Pos.CENTER);
		this.setBackground(new Background(new BackgroundFill(ColorConstants.MENU_BACKGROUND_COLOR, null, null)));
//		this.setBorder(new Border(new BorderStroke(ColorConstants.PRIMARY_COLOR, BorderStrokeStyle.SOLID,
//				new CornerRadii(4), BorderWidths.DEFAULT)));
		this.setPadding(new Insets(10));
		this.setSpacing(10);
		this.setPrefWidth(350);

		itemName = new PrimaryText("", 14, true, ColorConstants.PRIMARY_COLOR);
//		itemName.setWrappingWidth(300);

		priceTag = new PrimaryText(String.format("%.2f", item.getPrice()) + "$", 13, false,
				ColorConstants.PRIMARY_COLOR);

		FormButton buyButton = new FormButton("Buy", 13, true, ColorConstants.PRIMARY_COLOR) {

			@Override
			public void handleMouseClicked() {
				item.purchase();
			}
		};
		buyButton.setPadding(new Insets(5, 20, 5, 20));

		this.getChildren().addAll(itemName, priceTag, buyButton);

		update();
	}

	@Override
	public void update() {
		Thread thread = new Thread(() -> {
			while (!GameController.isGameEnded()) {
				try {
					if (!GameController.isPaused()) {
						Platform.runLater(() -> priceTag.setText(String.format("%.2f", item.getPrice()) + "$"));
						Platform.runLater(() -> itemName.setText(item.getName()));
					}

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
