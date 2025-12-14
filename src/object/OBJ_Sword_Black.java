package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Sword_Black extends Entity {

	public OBJ_Sword_Black(GamePane1 gp) {
		super(gp);

		type = type_sword;
		name = "Black Sword";
		item = new Image("/Objects/sword_black.png", gp.tileSize, gp.tileSize, true, false);
		attackValue = 2;
		description = "[" + name + "]\nA black sword.";
		motion1_duration = 5;
		motion2_duration = 25;
	}
}