package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Shield_Gold extends Entity {

	public OBJ_Shield_Gold(GamePane1 gp) {
		super(gp);

		type = type_shield;
		name = "Gold Shield";
		item = new Image("Objects/shield_gold.png", gp.tileSize, gp.tileSize, true, false);
		defenseValue = 3;
		description = "[" + name + "]\nAn gold shield.";
	}

}
