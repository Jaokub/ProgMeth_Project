package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Shield_Black extends Entity {

	public OBJ_Shield_Black(GamePane1 gp) {
		super(gp);

		type = type_shield;
		name = "Black Shield";
		item = new Image("Objects/shield_black.png", gp.tileSize, gp.tileSize, true, false);
		defenseValue = 2;
		description = "[" + name + "]\nAn black shield.";
	}

}
