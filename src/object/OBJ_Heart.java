package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Heart extends Entity {
	
	GamePane1 gp;
	
	public OBJ_Heart (GamePane1 gp) {
		super(gp);
		name = "Heart";
		
		image1 = new Image("/Objects/heart_full.png");
		image2 = new Image("/Objects/heart_half.png");
		image3 = new Image("/Objects/heart_blank.png");
	}
}
