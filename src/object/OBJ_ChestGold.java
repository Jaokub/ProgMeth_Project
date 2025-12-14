package object;

import entity.Entity;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import main.GamePane1;

public class OBJ_ChestGold extends Entity {

	public OBJ_ChestGold(GamePane1 gp) {
		super(gp);
		this.name = "Golden Chest";
		down1 = new Image("/Objects/chest_gold.png", gp.tileSize, gp.tileSize, true, false);
		collision = true;

		solidArea = new Rectangle();
		solidArea.setX(10);
		solidArea.setY(10);
		solidArea.setWidth(28);
		solidArea.setHeight(28);
		solidAreaDefaultX = (int) solidArea.getX();
		solidAreaDefaultY = (int) solidArea.getY();
	}
}
