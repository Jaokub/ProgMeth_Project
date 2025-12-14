package object;

import entity.Entity;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.image.Image;
import main.GamePane1;

public class OBJ_Speed extends Entity {
	GamePane1 gp;
	int value = 9;

	public OBJ_Speed(GamePane1 gp) {
		super(gp);

		this.gp = gp;
		
		type = type_consumable;
		name = "Speed Potion";
		item = new Image("Objects/Speed_postion.png", gp.tileSize, gp.tileSize, true, false);
		description = "[" + name + "]\nSpeed yourself\nby " + value + ".";

	}
	
	public void use(Entity entity) {
		entity.speed += value; 

	    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
	        entity.speed -= value;
	    }));

	    timeline.setCycleCount(1);
	    timeline.play();
		
	}
}
