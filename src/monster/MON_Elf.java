package monster;

import entity.Entity;

import javafx.scene.image.Image;
import main.GamePane1;

public class MON_Elf extends Entity {
	GamePane1 gp;

	public MON_Elf(GamePane1 gp, int x, int y) {
		super(gp);

		this.gp = gp;
		setWorldX(x);
		setWorldY(y);
		type = type_monster;
		name = "Elf";
		speed = 3;
		maxLife = 100;
		life = maxLife;
		attack = 20;
		defense = 3;
		exp = 40;

		solidArea.setX(16);
		solidArea.setY(16);
		solidArea.setWidth(64);
		solidArea.setHeight(80);
		solidAreaDefaultX = (int) solidArea.getX();
		solidAreaDefaultY = (int) solidArea.getY();
		attackArea.setWidth(70);
		attackArea.setHeight(96);

		getImage();
		getAttackImage();

	}

	public void getImage() {

		int i = 2;

		up1 = new Image("/monster/elf_up_1.png", gp.tileSize * i, gp.tileSize * i, true, false);
		up2 = new Image("/monster/elf_up_2.png", gp.tileSize * i, gp.tileSize * i, true, false);
		down1 = new Image("/monster/elf_down_1.png", gp.tileSize * i, gp.tileSize * i, true, false);
		down2 = new Image("/monster/elf_down_2.png", gp.tileSize * i, gp.tileSize * i, true, false);
		right1 = new Image("/monster/elf_right_1.png", gp.tileSize * i, gp.tileSize * i, true, false);
		right2 = new Image("/monster/elf_right_2.png", gp.tileSize * i, gp.tileSize * i, true, false);
		left1 = new Image("/monster/elf_left_1.png", gp.tileSize * i, gp.tileSize * i, true, false);
		left2 = new Image("/monster/elf_left_2.png", gp.tileSize * i, gp.tileSize * i, true, false);
	}

	public void getAttackImage() {
		int i = 2, j = 4;

		attackUp1 = new Image("/monster/elf_attack_up_1.png", gp.tileSize * i, gp.tileSize * j, true, false);
		attackUp2 = new Image("/monster/elf_attack_up_2.png", gp.tileSize * i, gp.tileSize * j, true, false);
		attackDown1 = new Image("/monster/elf_attack_down_1.png", gp.tileSize * i, gp.tileSize * j, true, false);
		attackDown2 = new Image("/monster/elf_attack_down_2.png", gp.tileSize * i, gp.tileSize * j, true, false);
		attackRight1 = new Image("/monster/elf_attack_right_1.png", gp.tileSize * j, gp.tileSize * i, true, false);
		attackRight2 = new Image("/monster/elf_attack_right_2.png", gp.tileSize * j, gp.tileSize * i, true, false);
		attackLeft1 = new Image("/monster/elf_attack_left_1.png", gp.tileSize * j, gp.tileSize * i, true, false);
		attackLeft2 = new Image("/monster/elf_attack_left_2.png", gp.tileSize * j, gp.tileSize * i, true, false);
	}

	public void setAction() {

		if (gp.bossStartMove == true) {

			if (getTileDistance(gp.player) < 10) {

				moveTowardPlayer(60);
			} else {

				// Get a random direction
				getRandomDirection();
			}

			// Check if it attacks
			if (attacking == false) {
				checkAttackOrNot(60, gp.tileSize * 5, gp.tileSize * 5);
			}
			if (attacking == true) {

			}
		}

	}

	public void damageReaction() {

		actionLockCounter = 0;
	}

	@Override
	public void update() {
		super.update();

		if (this.life <= 0) {
			gp.gameState = gp.gameWinState;
		}
	}
}
