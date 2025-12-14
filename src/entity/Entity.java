package entity;

import java.util.Random;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import main.GamePane1;

public class Entity {

	GamePane1 gp;
	protected Image up1, up2, down1, down2, right1, right2, left1, left2;
	protected Image attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1,
			attackRight2;
	public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
	protected Rectangle attackArea = new Rectangle(0, 0, 0, 0);
	public int solidAreaDefaultX, solidAreaDefaultY;
	public Image image1, image2, image3;
	public boolean collision = false;
	private boolean isAttackingSoundPlayed = false;
	public boolean immune = false;

	// ITEM (sword, shield,...)
	public Image item;

	// TYPE
	protected int type;
	protected final int type_player = 1;
	protected final int type_monster = 2;
	protected final int type_sword = 3;
	protected final int type_shield = 4;
	protected final int type_consumable = 5;

	// STATE
	public int worldX, worldY;
	public String direction = "down";
	public int spriteNum = 1;
	public boolean collisionOn = false;
	public boolean alive = true;
	protected boolean invincible = false;
	protected boolean attacking = false;
	protected boolean dying = false;
	protected boolean onPath = false;
	private boolean hpBaron = false;

	// COUNTER
	protected int spriteCounter = 0;
	protected int actionLockCounter = 0;
	protected int invincibleCounter = 0;
	protected int shotAvailableCounter = 0;
	protected int doorContextCounter = 180;
	private int dyingCounter = 0;
	private int hpBarCounter = 0;

	// CHARACTER ATTRIBUTES
	public int speed;
	public int maxLife;
	public int life;
	public int level;
	public int maxMana;
	public int mana;
	public int strength;
	public int dexterity;
	public int attack;
	public int defense;
	public int exp;
	public int nextlevelExp;
	public Entity currentWeapon;
	public Entity currentShield;
	public boolean respawning = false;
	protected String name;
	protected Projectile projectile;
	protected int motion1_duration = 40;
	protected int motion2_duration = 85;
	protected int attackBonus = 0;

	// ITEM ATTRIBUTES
	public String description = "";
	protected int attackValue;
	protected int defenseValue;
	protected int useCost;

	public Entity(GamePane1 gp) {
		this.gp = gp;
	}

	protected int getCenterX() {
		int centerX = (int) (worldX + left1.getWidth() / 2);
		return centerX;
	}

	protected int getCenterY() {
		int centerY = (int) (worldY + up1.getHeight() / 2);
		return centerY;
	}

	protected int getXdistance(Entity target) {
		int xDistance = Math.abs(getCenterX() - target.getCenterX());
		return xDistance;
	}

	protected int getYdistance(Entity target) {
		int yDistance = Math.abs(getCenterY() - target.getCenterY());
		return yDistance;
	}

	protected int getTileDistance(Entity target) {
		int tileDistance = (getXdistance(target) + getYdistance(target)) / gp.tileSize;
		return tileDistance;
	}

	protected int getGoalCol(Entity target) {
		int goalCol = (int) ((target.worldX + target.solidArea.getX()) / gp.tileSize);
		return goalCol;
	}

	protected int getGoalRow(Entity target) {
		int goalRow = (int) ((target.worldY + target.solidArea.getY()) / gp.tileSize);
		return goalRow;
	}

	protected void setAction() {
	}

	// monster reaction when get damage
	protected void damageReaction() {
	};

	// set time before monster respawn
	protected void scheduleRespawn(int i) {
	}

	protected void use(Entity entity) {
	};

	protected void checkCollision() {

		collisionOn = false;
		gp.checkCollis.checkTile(this);
		gp.checkCollis.checkObject(this, false);
		gp.checkCollis.checkEntity(this, gp.monster);
		boolean contactPlayer = gp.checkCollis.checkPlayer(this);

		if (this.type == type_monster && contactPlayer) {
			damagePlayer(attack);
		}
	}

	public void update() {

		if (attacking == true) {
			attacking();
		} else {
			setAction();
			checkCollision();

			if (name.equals("Elf") && gp.bossStartMove == false) {
				return;
			}
			// IF COLLISION IS FALSE, ENTITY CAN MOVE
			if (collisionOn == false) {
				switch (direction) {
				case "up":
					worldY -= speed;
					break;
				case "down":
					worldY += speed;
					break;
				case "left":
					worldX -= speed;
					break;
				case "right":
					worldX += speed;
					break;
				}
			}

			spriteCounter++;
			if (spriteCounter > 10) {
				if (spriteNum == 1) {
					spriteNum = 2;
				} else if (spriteNum == 2) {

					spriteNum = 1;
				}
				spriteCounter = 0;
			}
		}

		if (invincible == true) {
			invincibleCounter++;
			if (invincibleCounter > 40) {
				invincible = false;
				invincibleCounter = 0;
			}
		}

		if (shotAvailableCounter < 30) {
			shotAvailableCounter++;
		}
	}

	protected void checkStopChasingOrNot(Entity target, int distance, int rate) {

		if (getTileDistance(target) > distance) {
			int i = new Random().nextInt(rate);
			if (i == 0) {
				onPath = false;
			}
		}
	}

	protected void checkAttackOrNot(int rate, int straight, int holizontal) {

		boolean targetInRange = false;
		int xDis = getXdistance(gp.player);
		int yDis = getYdistance(gp.player);

		switch (direction) {
		case "up":
			if (gp.player.getCenterY() < getCenterY() && yDis < straight && xDis < holizontal) {
				targetInRange = true;
			}
			break;
		case "down":
			if (gp.player.getCenterY() > getCenterY() && yDis < straight && xDis < holizontal) {
				targetInRange = true;
			}
			break;
		case "left":
			if (gp.player.getCenterX() < getCenterX() && xDis < straight && yDis < holizontal) {
				targetInRange = true;
			}
			break;
		case "right":
			if (gp.player.getCenterX() > getCenterX() && xDis < straight && yDis < holizontal) {
				targetInRange = true;
			}
			break;
		}

		if (targetInRange == true) {
			// Check if it initiates an attack
			int i = new Random().nextInt(rate);
			if (i == 0) {
				attacking = true;
				spriteNum = 1;
				spriteCounter = 0;
				shotAvailableCounter = 0;
				Timeline delay = new Timeline(new KeyFrame(Duration.seconds(0.4), e -> gp.playSE(0)));
				delay.setCycleCount(1);
				delay.play();
			}
		}
	}

	protected void checkShootOrNot(int rate, int shotInterval) {

		int i = new Random().nextInt(rate);
		if (i > 197 && projectile.alive == false && shotAvailableCounter == shotInterval) {

			projectile.set(worldX, worldY, direction, true, this);
			gp.projectileList.add(projectile);
			shotAvailableCounter = 0;
		}
	}

	protected void getRandomDirection() {

		actionLockCounter++;

		if (actionLockCounter == 120) {

			Random random = new Random();
			int i = random.nextInt(100) + 1;

			if (i <= 25) {
				direction = "up";
			}
			if (i > 25 && i <= 50) {
				direction = "down";
			}
			if (i > 50 && i <= 75) {
				direction = "left";
			}
			if (i > 75 && i <= 100) {
				direction = "right";
			}
			actionLockCounter = 0;
		}
	}

	protected void moveTowardPlayer(int interval) {

		actionLockCounter++;

		if (actionLockCounter > interval) {

			if (getXdistance(gp.player) > getYdistance(gp.player)) {
				if (gp.player.getCenterX() < getCenterX()) {
					direction = "left";
				} else {
					direction = "right";
				}
			} else if (getXdistance(gp.player) < getYdistance(gp.player)) {
				if (gp.player.getCenterY() < getCenterY()) {
					direction = "up";
				} else {
					direction = "down";
				}
			}
			actionLockCounter = 0;
		}
	}

	protected void attacking() {

		spriteCounter++;

		if (spriteCounter <= motion1_duration) {
			spriteNum = 1;
		}
		if (spriteCounter > motion1_duration && spriteCounter <= motion2_duration) {
			spriteNum = 2;

			// Save the current worldX, worldY, solidArea
			int currentWorldX = worldX;
			int currentWorldY = worldY;
			int solidAreaWidth = (int) solidArea.getWidth();
			int solidAreaHeight = (int) solidArea.getHeight();

			// Adjust player's worldX/Y for the attackArea
			switch (direction) {
			case "up":
				worldY -= attackArea.getHeight();
				break;
			case "down":
				worldY += attackArea.getHeight();
				break;
			case "left":
				worldX -= attackArea.getWidth();
				break;
			case "right":
				worldX += attackArea.getWidth();
				break;
			}

			// attackArea becomes solidArea
			solidArea.setWidth(attackArea.getWidth());
			solidArea.setHeight(attackArea.getHeight());

			if (type == type_monster) {
				if (gp.checkCollis.checkPlayer(this) == true) {
					if(immune) {
						return;
					}
					damagePlayer(attack);
				}
			} else {
				// Check monster collision with the updated worldX, worldY and solidArea
				int monsterIndex = gp.checkCollis.checkEntity(this, gp.monster);
				gp.player.damageMonster(monsterIndex, attack);

				if (!isAttackingSoundPlayed) {
					gp.playSE(0);
					isAttackingSoundPlayed = true;
				}
			}

			// After checking collision, restore the original data
			worldX = currentWorldX;
			worldY = currentWorldY;
			solidArea.setWidth(solidAreaWidth);
			solidArea.setHeight(solidAreaHeight);

		}
		if (spriteCounter > motion2_duration) {
			spriteNum = 1;
			spriteCounter = 0;
			attacking = false;
			isAttackingSoundPlayed = false;
		}

	}

	protected void damagePlayer(int attack) {

		if (gp.player.invincible == false) {
			// we can give damage
			int damage = attack - gp.player.defense;
			if (damage < 0) {
				damage = 0;
			}
			if (immune) {
				return;
			}
			gp.player.life -= damage;

			if (gp.player.life < 0) {
				gp.player.life = 0;
			}
			gp.player.invincible = true;
		}

	}

	public void draw(GraphicsContext g2) {
		// ต้องวาด animation ตอนตายก่อน
		if (dying == true) {
			dyingAnimation(g2);
		}

		// ถ้า Monster กำลัง Respawning → ไม่ต้องวาด
		if (respawning)
			return;

		Image image = null;
		int screenX = worldX - gp.player.worldX + gp.player.screenX;
		int screenY = worldY - gp.player.worldY + gp.player.screenY;

		if (worldX + gp.tileSize * 2 > gp.player.worldX - gp.player.screenX
				&& worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
				&& worldY + gp.tileSize * 2 > gp.player.worldY - gp.player.screenY
				&& worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

			int tempScreenX = screenX;
			int tempScreenY = screenY;

			switch (direction) {
			case "up":
				if (attacking == false) {
					if (spriteNum == 1) {
						image = up1;
					}
					if (spriteNum == 2) {
						image = up2;
					}
				}
				if (attacking == true) {
					tempScreenY = (int) (screenY - up1.getHeight());
					if (spriteNum == 1) {
						image = attackUp1;
					}
					if (spriteNum == 2) {
						image = attackUp2;
					}
				}
				break;
			case "down":
				if (attacking == false) {
					if (spriteNum == 1) {
						image = down1;
					}
					if (spriteNum == 2) {
						image = down2;
					}
				}
				if (attacking == true) {
					if (spriteNum == 1) {
						image = attackDown1;
					}
					if (spriteNum == 2) {
						image = attackDown2;
					}
				}
				break;
			case "right":
				if (attacking == false) {
					if (spriteNum == 1) {
						image = right1;
					}
					if (spriteNum == 2) {
						image = right2;
					}
				}
				if (attacking == true) {
					if (spriteNum == 1) {
						image = attackRight1;
					}
					if (spriteNum == 2) {
						image = attackRight2;
					}
				}
				break;
			case "left":
				if (attacking == false) {
					if (spriteNum == 1) {
						image = left1;
					}
					if (spriteNum == 2) {
						image = left2;
					}
				}
				if (attacking == true) {
					tempScreenX = (int) (screenX - left1.getWidth());
					if (spriteNum == 1) {
						image = attackLeft1;
					}
					if (spriteNum == 2) {
						image = attackLeft2;
					}
				}
				break;
			default:
				image = up1;
				break;
			}

			// monster Hp Bar
			if (type == 2 && hpBaron == true) {

				double oneScale = (double) gp.tileSize / maxLife;
				double hpBar = oneScale * life;

				// outline
				g2.setFill(Color.rgb(35, 35, 35));
				g2.fillRect(screenX - 1, screenY - 16, gp.tileSize, 12);

				// innerline
				g2.setFill(Color.rgb(255, 0, 30));
				g2.fillRect(screenX, screenY - 15, (int) hpBar, 10);

				hpBarCounter++;

				if (hpBarCounter > 600) {
					hpBarCounter = 0;
					hpBaron = false;
				}
			}

			if (invincible == true) {
				hpBaron = true;
				hpBarCounter = 0;
				g2.setGlobalAlpha(0.4);
			}

			// ไปกำหนดขนาดรูปเองตอนสร้าง (new Image)
			if (image != null) {
				g2.drawImage(image, tempScreenX, tempScreenY);
			}

			g2.setGlobalAlpha(1.0);
		}
	}

	protected void dyingAnimation(GraphicsContext g2) {
		dyingCounter++;
		int i = 5;

		if (dyingCounter <= i) {
			g2.setGlobalAlpha(0);
		}
		if (dyingCounter > i && dyingCounter <= i * 2) {
			g2.setGlobalAlpha(1);
		}
		if (dyingCounter > i * 2 && dyingCounter <= i * 3) {
			g2.setGlobalAlpha(0);
		}
		if (dyingCounter > i * 3 && dyingCounter <= i * 4) {
			g2.setGlobalAlpha(1);
		}
		if (dyingCounter > i * 4 && dyingCounter <= i * 5) {
			g2.setGlobalAlpha(0);
		}
		if (dyingCounter > i * 5 && dyingCounter <= i * 6) {
			g2.setGlobalAlpha(1);
		}
		if (dyingCounter > i * 6 && dyingCounter <= i * 7) {
			g2.setGlobalAlpha(0);
		}
		if (dyingCounter > i * 7 && dyingCounter <= i * 8) {
			g2.setGlobalAlpha(1);
		}
		if (dyingCounter > i * 8) {
			// ย้ายการ scheduleRespawn มาตรงนี้
			for (int idx = 0; idx < gp.monster.length; ++idx) {
				if (gp.monster[idx] != null && gp.monster[idx].dying == true) {
					// invincible = false;
					gp.monster[idx].scheduleRespawn(idx);
				}
			}
			dying = false;
			alive = false;

		}
	}

	protected void searchPath(int goalCol, int goalRow) {

		int startCol = (int) ((worldX + solidArea.getX()) / gp.tileSize);
		int startRow = (int) ((worldY + solidArea.getY()) / gp.tileSize);

		gp.pFinder.setNodes(startCol, startRow, goalCol, goalRow, this);

		if (gp.pFinder.search() == true) {

			// Next worldX and worldY
			int nextX = gp.pFinder.pathList.get(0).col * gp.tileSize;
			int nextY = gp.pFinder.pathList.get(0).row * gp.tileSize;

			// Entity's solidArea position
			int enLeftX = (int) (worldX + solidArea.getX());
			int enRightX = (int) (worldX + solidArea.getX() + solidArea.getWidth());
			int enTopY = (int) (worldY + solidArea.getY());
			int enBottomY = (int) (worldY + solidArea.getY() + solidArea.getHeight());

			if (enTopY > nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
				direction = "up";
			} else if (enTopY < nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
				direction = "down";
			} else if (enTopY >= nextY && enBottomY < nextY + gp.tileSize) {
				// left or right
				if (enLeftX > nextX) {
					direction = "left";
				}
				if (enLeftX < nextX) {
					direction = "right";
				}
			} else if (enTopY > nextY && enLeftX > nextX) {
				// up or left
				direction = "up";
				checkCollision();
				if (collisionOn == true) {
					direction = "left";
				}
			} else if (enTopY > nextY && enLeftX < nextX) {
				// up or right
				direction = "up";
				checkCollision();
				if (collisionOn == true) {
					direction = "right";
				}
			} else if (enTopY < nextY && enLeftX > nextX) {
				// down or left
				direction = "down";
				checkCollision();
				if (collisionOn == true) {
					direction = "left";
				}
			} else if (enTopY < nextY && enLeftX < nextX) {
				// down or right
				direction = "down";
				checkCollision();
				if (collisionOn == true) {
					direction = "right";
				}
			}
		}
	}

	protected void addAttackBonus(int value, int durationSeconds) {
		attackBonus += value;

		Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(durationSeconds), e -> {
			attackBonus -= value;
		}));
		timeline.setCycleCount(1);
		timeline.play();
	}

	protected int getWorldX() {
		return worldX;
	}

	protected void setWorldX(int worldX) {
		this.worldX = worldX;
	}

	protected int getWorldY() {
		return worldY;
	}

	protected void setWorldY(int worldY) {
		this.worldY = worldY;
	}

}
