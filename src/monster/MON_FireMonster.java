package monster;

import entity.Entity;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import main.GamePane1;
import object.OBJ_Fireball;

public class MON_FireMonster extends Entity {

	GamePane1 gp;
	private int spawnX, spawnY;
	private int respawnTime = 10000; // 10 seconds
	private long deathTime = -1;
	private int monsterIndex;

	public MON_FireMonster(GamePane1 gp, int x, int y) {
		super(gp);
		type = type_monster;
		this.gp = gp;

		this.spawnX = x;
		this.spawnY = y;
		setWorldX(x);
		setWorldY(y);

		respawning = false;
		speed = 1;
		maxLife = 10;
		life = maxLife;
		attack = 10;
		defense = 0;
		exp = 4;
		projectile = new OBJ_Fireball(gp);
		name = "Fire Monster";

		solidArea = new Rectangle();
		solidArea.setX(3);
		solidArea.setY(18);
		solidArea.setWidth(42);
		solidArea.setHeight(30);
		solidAreaDefaultX = (int) solidArea.getX();
		solidAreaDefaultY = (int) solidArea.getY();

		getImage();
	}

	public void getImage() {

		up1 = new Image("/monster/fire_up_1.png", gp.tileSize, gp.tileSize, true, false);
		up2 = new Image("/monster/fire_up_2.png", gp.tileSize, gp.tileSize, true, false);
		down1 = new Image("/monster/fire_down_1.png", gp.tileSize, gp.tileSize, true, false);
		down2 = new Image("/monster/fire_down_2.png", gp.tileSize, gp.tileSize, true, false);
		right1 = new Image("/monster/fire_right_1.png", gp.tileSize, gp.tileSize, true, false);
		right2 = new Image("/monster/fire_right_2.png", gp.tileSize, gp.tileSize, true, false);
		left1 = new Image("/monster/fire_left_1.png", gp.tileSize, gp.tileSize, true, false);
		left2 = new Image("/monster/fire_left_2.png", gp.tileSize, gp.tileSize, true, false);
	}

	public void setAction() {
		if (respawning)
			return;

		if (onPath == true) {

			// Check if it stops chasing
			checkStopChasingOrNot(gp.player, 15, 100);

			// Search the direction to go
			searchPath(getGoalCol(gp.player), getGoalRow(gp.player));

			// Check if it shoots a projectile
			checkShootOrNot(200, 30);

		} else {

			// Get a random direction
			getRandomDirection();
		}

	}

	public void damageReaction() {
		actionLockCounter = 0;
//		direction = gp.player.direction;
		onPath = true;

	}

	public void scheduleRespawn(int index) {
		this.respawning = true;
		this.deathTime = System.currentTimeMillis();
		monsterIndex = index;

	}

	@Override
	public void update() {
		if (this.respawning) {
			long elapsedTime = (System.currentTimeMillis() - deathTime) - gp.totalPauseDuration;

			if (elapsedTime >= respawnTime) {
				respawn();
				deathTime = -1;
			}
			return;

		}

		if (life > 0) {
			super.update();
		}
	}

	// respawn monster
	private void respawn() {
		alive = true;
		dying = false;
		MON_FireMonster newMonster = new MON_FireMonster(gp, this.spawnX, this.spawnY);
		gp.monster[monsterIndex] = newMonster;

		gp.totalPauseDuration = 0;
	}
}
