package controller;

import gui.pane.UpgradeCardPane;
import gui.pane.ShopPane;
import gui.pane.SpecialItemCardPane;
import model.items.DamageUpgrade;
import model.items.IncomeUpgrade;
import model.items.InstantDamage;
import model.items.TimeExtend;

public class ShopController {
	public static ShopPane shopPane;
	private static double damageMultiplier;
	private static double incomeMultiplier;
	
	public static void setup(ShopPane shopPane) {
		ShopController.shopPane = shopPane;
		newGame();
		update();
	}
	
	private static void newGame() {
		setDamageMultiplier(1);
		setIncomeMultiplier(1);
		shopPane.getChildren().add(new UpgradeCardPane(new DamageUpgrade("Damage")));
		shopPane.getChildren().add(new UpgradeCardPane(new IncomeUpgrade("Income")));
		shopPane.getChildren().add(new SpecialItemCardPane(new TimeExtend("Time Extend")));
		shopPane.getChildren().add(new SpecialItemCardPane(new InstantDamage("Instant Damage")));
	}

	public static double getDamageMultiplier() {
		return damageMultiplier;
	}

	public static void setDamageMultiplier(double damageMultiplier) {
		ShopController.damageMultiplier = damageMultiplier;
	}

	public static double getIncomeMultiplier() {
		return incomeMultiplier;
	}

	public static void setIncomeMultiplier(double incomeMultiplier) {
		ShopController.incomeMultiplier = incomeMultiplier;
	}
	
	private static void update() {
		
		
	}
	
}