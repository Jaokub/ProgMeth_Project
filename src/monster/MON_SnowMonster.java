package monster;

import entity.Entity;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;
import main.GamePane1;

public class MON_SnowMonster extends Entity {

	GamePane1 gp;
	private int spawnX, spawnY;
	private int respawnTime = 10000; // 10 seconds
	private long deathTime = -1;
	private int monsterIndex;

	public MON_SnowMonster(GamePane1 gp, int x, int y) {
		super(gp);
		type = type_monster;
		this.gp = gp;

		this.spawnX = x;
		this.spawnY = y;
		setWorldX(x);
		setWorldY(y);

		respawning = false;
		speed = 2;
		maxLife = 15;
		life = maxLife;
		attack = 15;
		defense = 0;
		exp = 6;
		name = "Snow Monster";

		solidArea = new Rectangle();
		solidArea.setX(0);
		solidArea.setY(15);
		solidArea.setWidth(48);
		solidArea.setHeight(33);
		solidAreaDefaultX = (int) solidArea.getX();
		solidAreaDefaultY = (int) solidArea.getY();

		getImage();
	}

	public void getImage() {

		up1 = new Image("/monster/monster03up1.png", gp.tileSize, gp.tileSize, true, false);
		up2 = new Image("/monster/monster03up2.png", gp.tileSize, gp.tileSize, true, false);
		down1 = new Image("/monster/monster03down1.png", gp.tileSize, gp.tileSize, true, false);
		down2 = new Image("/monster/monster03down2.png", gp.tileSize, gp.tileSize, true, false);
		right1 = new Image("/monster/monster03right01.png", gp.tileSize, gp.tileSize, true, false);
		right2 = new Image("/monster/monster03right02.png", gp.tileSize, gp.tileSize, true, false);
		left1 = new Image("/monster/monster03left01.png", gp.tileSize, gp.tileSize, true, false);
		left2 = new Image("/monster/monster03lef02t.png", gp.tileSize, gp.tileSize, true, false);
	}

	public void setAction() {

		if (respawning)
			return;

		if (onPath == true) {

			// Check if it stops chasing
			checkStopChasingOrNot(gp.player, 15, 100);

			// Search the direction to go
			searchPath(getGoalCol(gp.player), getGoalRow(gp.player));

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
		MON_SnowMonster newMonster = new MON_SnowMonster(gp, this.spawnX, this.spawnY);
		gp.monster[monsterIndex] = newMonster;

		gp.totalPauseDuration = 0;
	}
}
