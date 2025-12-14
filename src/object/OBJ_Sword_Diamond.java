package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Sword_Diamond extends Entity {

	public OBJ_Sword_Diamond(GamePane1 gp) {
		super(gp);

		type = type_sword;
		name = "Diamond Sword";
		item = new Image("/Objects/sword_diamond.png", gp.tileSize, gp.tileSize, true, false);
		attackValue = 4;
		description = "[" + name + "]\nA diamond sword.";
		motion1_duration = 5;
		motion2_duration = 25;
	}
}

