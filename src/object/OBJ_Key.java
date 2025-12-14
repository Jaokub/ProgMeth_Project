package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Key extends Entity {

	public OBJ_Key(GamePane1 gp) {
		super(gp);

		this.name = "Key";
		down1 = new Image("/Objects/key.png", gp.tileSize * 0.7, gp.tileSize * 0.7, true, false);
		item = new Image("/Objects/key.png", gp.tileSize, gp.tileSize, true, false);
		description = "[" + name + "]\nIs it used for \nopening something?";
	}
}
