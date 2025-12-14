package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Sword_Gold extends Entity {

	public OBJ_Sword_Gold(GamePane1 gp) {
		super(gp);

		type = type_sword;
		name = "Gold Sword";
		item = new Image("/Objects/sword_gold.png", gp.tileSize, gp.tileSize, true, false);
		attackValue = 3;
		description = "[" + name + "]\nA gold sword.";
		motion1_duration = 5;
		motion2_duration = 25;
	}
}
