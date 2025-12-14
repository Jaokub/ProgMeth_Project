package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Shield_Diamond extends Entity{
	
	public OBJ_Shield_Diamond (GamePane1 gp) {
		super(gp);

		type = type_shield;
		name = "Diamond Shield";
		item = new Image("Objects/shield_diamond.png", gp.tileSize, gp.tileSize, true, false);
		defenseValue = 4;
		description = "[" + name + "]\nAn diamond shield.";
	}

}
