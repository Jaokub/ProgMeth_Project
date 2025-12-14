package object;

import entity.Entity;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import main.GamePane1;

public class OBJ_Door extends Entity {

	public OBJ_Door(GamePane1 gp) {
		super(gp);
		name = "Door";
		down1 = new Image("/Objects/Door.png", gp.tileSize, gp.tileSize, true, false);
		collision = true;

		solidArea = new Rectangle();
		solidArea.setX(0);
		solidArea.setY(16);
		solidArea.setWidth(48);
		solidArea.setHeight(32);
		solidAreaDefaultX = (int) solidArea.getX();
		solidAreaDefaultY = (int) solidArea.getY();
	}
}
