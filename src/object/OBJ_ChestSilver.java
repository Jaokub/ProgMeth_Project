package object;

import entity.Entity;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import main.GamePane1;

public class OBJ_ChestSilver extends Entity {

	public OBJ_ChestSilver(GamePane1 gp) {
		super(gp);
		this.name = "Silver Chest";
		down1 = new Image("/Objects/chest_silver.png", gp.tileSize, gp.tileSize, true, false);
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