package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Shield_Normal extends Entity {

	public OBJ_Shield_Normal(GamePane1 gp) {
		super(gp);

		type = type_shield;
		name = "Wood Shield";
		item = new Image("Objects/shield_wood.png", gp.tileSize, gp.tileSize, true, false);
		defenseValue = 1;
		description = "[" + name + "]\nAn old shield.";
	}

}
