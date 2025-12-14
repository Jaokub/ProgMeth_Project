package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_ManaCrystal extends Entity {

	GamePane1 gp;
	
	public OBJ_ManaCrystal(GamePane1 gp) {
		super(gp);
		this.gp = gp;
		
		name = "Mana Crystal";
		image1 = new Image("/Objects/manacrystal_full.png");
		image2 = new Image("/Objects/manacrystal_blank.png");
	}
	
	
	
}
