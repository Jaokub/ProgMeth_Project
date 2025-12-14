package object;

import entity.Entity;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Potion_Heal extends Entity {

	GamePane1 gp;
	int value = 5;

	public OBJ_Potion_Heal(GamePane1 gp) {
		super(gp);

		this.gp = gp;
		
		type = type_consumable;
		name = "Heal Potion";
		item = new Image("Objects/potion_heal.png", gp.tileSize, gp.tileSize, true, false);
		description = "[" + name + "]\nHeals your life\nby " + value + ".";

	}
	public void use(Entity entity) {
		
		entity.life += value;
		if (gp.player.life > gp.player.maxLife) {
			gp.player.life = gp.player.maxLife;
		}
	}
}
