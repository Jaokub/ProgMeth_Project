package object;

import entity.Entity;
import entity.Projectile;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Fireball extends Projectile {

	GamePane1 gp;
	
	public OBJ_Fireball(GamePane1 gp) {
		super(gp);
		this.gp = gp;
		name = "Fireball";
		speed = 7;
		maxLife = 30;
		life = maxLife;
		attack = 2;
		useCost = 1;
		alive = false;
		getImage();
	}
	
	public void getImage() {
		up1 = new Image("/projectile/fireball_up_1.png", gp.tileSize, gp.tileSize, true, false);
		up2 = new Image("/projectile/fireball_up_2.png", gp.tileSize, gp.tileSize, true, false);
		down1 = new Image("/projectile/fireball_down_1.png", gp.tileSize, gp.tileSize, true, false);
		down2 = new Image("/projectile/fireball_down_2.png", gp.tileSize, gp.tileSize, true, false);
		left1 = new Image("/projectile/fireball_left_1.png", gp.tileSize, gp.tileSize, true, false);
		left2 = new Image("/projectile/fireball_left_2.png", gp.tileSize, gp.tileSize, true, false);
		right1 = new Image("/projectile/fireball_right_1.png", gp.tileSize, gp.tileSize, true, false);
		right2 = new Image("/projectile/fireball_right_2.png", gp.tileSize, gp.tileSize, true, false);
	}
	
	public boolean haveResource(Entity user) {
		
		boolean haveResource = false;
		if (user.mana >= useCost) haveResource = true;
		return haveResource;
	}
	
	public void subtractResource(Entity user) {
		user.mana -= useCost;
	}
	
}
