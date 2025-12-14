package object;

import entity.Entity;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.util.Duration;
import main.GamePane1;

public class OBJ_Slow_Potion extends Entity {
	GamePane1 gp;
	

	public OBJ_Slow_Potion(GamePane1 gp) {
		super(gp);

		this.gp = gp;
		
		type = type_consumable;
		name = "Time-Stop Potion";
		item = new Image("Objects/slow_potion.png", gp.tileSize, gp.tileSize, true, false);
		description = "[" + name + "]\nSlow entire enemy.";

	}
	public void use(Entity entity) {
	    for (Entity enemy : gp.monster) {
	        if (enemy != null) {
	        	int temp = enemy.speed;
	            enemy.speed =0; 
	            
	            
	            
	            Timeline slowTimer = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
	                enemy.speed = temp;
	                
	            }));
	            slowTimer.setCycleCount(1);
	            slowTimer.play();
	        }
	    }
	}
}
