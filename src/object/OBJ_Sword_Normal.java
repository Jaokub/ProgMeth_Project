package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Sword_Normal extends Entity {

	public OBJ_Sword_Normal(GamePane1 gp) {
		super(gp);

		type = type_sword;
		name = "Normal Sword";
		item = new Image("/Objects/sword_normal.png", gp.tileSize, gp.tileSize, true, false);
		attackValue = 1;
		description = "[" + name + "]\nAn old sword.";
		motion1_duration = 5;
		motion2_duration = 25;
	}

}
