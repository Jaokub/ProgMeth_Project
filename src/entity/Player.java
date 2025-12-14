package entity;

import java.util.ArrayList;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import main.GamePane1;

import main.KeyHandler;
import object.OBJ_Key;
import object.OBJ_Potion_Heal;
import object.OBJ_Shield_Black;
import object.OBJ_Shield_Diamond;
import object.OBJ_Shield_Gold;
import object.OBJ_Shield_Normal;
import object.OBJ_Slow_Potion;
import object.OBJ_SnowBall;
import object.OBJ_Speed;
import object.OBJ_Sword_Black;
import object.OBJ_Sword_Diamond;
import object.OBJ_Sword_Gold;
import object.OBJ_Sword_Normal;

public class Player extends Entity {
	GamePane1 gp;
	KeyHandler keyH;

	public final int screenX;
	public final int screenY;

	public ArrayList<Entity> inventory = new ArrayList<>();
	public final int maxInventorySize = 20;
	int hasKey = 0;

	private Timeline manaRegenTimer;

	public Player(GamePane1 gp, KeyHandler keyH) {

		super(gp);

		this.gp = gp;
		this.keyH = keyH;
		setDefaultValues();
		getPlayerImage();
		getPlayerAttackImage();
		setItems();

		screenX = gp.SCREEN_WIDTH / 2 - (gp.tileSize / 2);
		screenY = gp.SCREEN_HEIGHT / 2 - (gp.tileSize / 2);

		solidArea = new Rectangle();
		solidArea.setX(15);
		solidArea.setY(20);
		solidAreaDefaultX = (int) solidArea.getX();
		solidAreaDefaultY = (int) solidArea.getY();
		solidArea.setWidth(18);
		solidArea.setHeight(24);

		attackArea.setWidth(36);
		attackArea.setHeight(36);

	}

	public void setDefaultValues() {

		setWorldX(gp.tileSize * 9); // can change number later to locate player starting position
		setWorldY(gp.tileSize * 44); // can change number later to locate player starting position
		speed = 4;
		direction = "down";

		// PLAYER STATUS
		level = 1;
		maxLife = 6;
		life = maxLife;
		maxMana = 4;
		mana = maxMana;
		strength = 1;
		exp = 0;
		nextlevelExp = 5;

		currentWeapon = new OBJ_Sword_Normal(gp);
		currentShield = new OBJ_Shield_Normal(gp);
		projectile = new OBJ_SnowBall(gp);// must change after add new projectile
		dexterity = 1;// depend on sheild'def
		defense = getDefense(); // decided by strength and atk
		attack = getAttack(); // decided by dexterity and def
		maxLife = 6;
		life = maxLife;

		invincible = false;
	}

	public void setItems() {

		inventory.clear();
		inventory.add(currentWeapon);
		inventory.add(currentShield);

	}

	public int getAttack() {
		motion1_duration = currentWeapon.motion1_duration;
		motion2_duration = currentWeapon.motion2_duration;
		return attack = (strength + currentWeapon.attackValue) + attackBonus;
	}

	public int getDefense() {
		return defense = dexterity + currentShield.defenseValue;
	}

	public void getPlayerImage() {

		up1 = new Image("/player/boy_up_1.png", gp.tileSize, gp.tileSize, true, false);
		up2 = new Image("/player/boy_up_2.png", gp.tileSize, gp.tileSize, true, false);
		down1 = new Image("/player/boy_down_1.png", gp.tileSize, gp.tileSize, true, false);
		down2 = new Image("/player/boy_down_2.png", gp.tileSize, gp.tileSize, true, false);
		right1 = new Image("/player/boy_right_1.png", gp.tileSize, gp.tileSize, true, false);
		right2 = new Image("/player/boy_right_2.png", gp.tileSize, gp.tileSize, true, false);
		left1 = new Image("/player/boy_left_1.png", gp.tileSize, gp.tileSize, true, false);
		left2 = new Image("/player/boy_left_2.png", gp.tileSize, gp.tileSize, true, false);
	}

	public void getPlayerAttackImage() {

		attackUp1 = new Image("/player/boy_attack_up_1.png", gp.tileSize, gp.tileSize * 2, false, false);
		attackUp2 = new Image("/player/boy_attack_up_2.png", gp.tileSize, gp.tileSize * 2, false, false);
		attackDown1 = new Image("/player/boy_attack_down_1.png", gp.tileSize, gp.tileSize * 2, false, false);
		attackDown2 = new Image("/player/boy_attack_down_2.png", gp.tileSize, gp.tileSize * 2, false, false);
		attackRight1 = new Image("/player/boy_attack_right_1.png", gp.tileSize * 2, gp.tileSize, false, false);
		attackRight2 = new Image("/player/boy_attack_right_2.png", gp.tileSize * 2, gp.tileSize, false, false);
		attackLeft1 = new Image("/player/boy_attack_left_1.png", gp.tileSize * 2, gp.tileSize, false, false);
		attackLeft2 = new Image("/player/boy_attack_left_2.png", gp.tileSize * 2, gp.tileSize, false, false);
	}

	public void update() {

		if (attacking) {

			attacking();
			return;
		}

		if (keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true
				|| keyH.enterPressed == true) {

			if (keyH.upPressed) {
				direction = "up";

			} else if (keyH.downPressed) {
				direction = "down";

			} else if (keyH.leftPressed) {
				direction = "left";

			} else if (keyH.rightPressed) {
				direction = "right";

			}

			// CHECK TILE COLLISION
			collisionOn = false;
			gp.checkCollis.checkTile(this);

			// CHECK OBJECT COLLISION
			int objIndex = gp.checkCollis.checkObject(this, true);

			pickUpObject(objIndex);

			// CHECK MONSTER COLLISION
			int monsterIndex = gp.checkCollis.checkEntity(this, gp.monster);

			contactMonster(monsterIndex);

			// CHECK ATTACKING
			if (gp.keyH.enterPressed) {
				attacking = true;
				gp.keyH.enterPressed = false;
			}

			// if collision is false, player can move
			if (collisionOn == false) {
				switch (direction) {
				case "up":
					setWorldY(getWorldY() - speed);
					break;
				case "down":
					setWorldY(getWorldY() + speed);
					break;
				case "left":
					setWorldX(getWorldX() - speed);
					break;
				case "right":
					setWorldX(getWorldX() + speed);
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

		if (gp.keyH.shotKeyPressed == true && projectile.alive == false && shotAvailableCounter == 30
				&& projectile.haveResource(this) == true) {

			// Set default coordinates direction and user
			projectile.set(getWorldX(), getWorldY(), direction, true, this);

			// Subtract the mana by useCost
			projectile.subtractResource(this);

			// Add it to the list
			gp.projectileList.add(projectile);

			startManaRegen();

			gp.playSE(3);
			gp.sound.setVolume(0.6f);

			shotAvailableCounter = 0;

		}

		if (invincible == true) {
			invincibleCounter++;
			if (invincibleCounter > 60) {
				invincible = false;
				invincibleCounter = 0;
			}
		}

		if (shotAvailableCounter < 30) {
			shotAvailableCounter++;
		}

		if (keyH.godModeOn == false) {
			
			if (life <= 0) {
				gp.gameState = gp.gameOverState;
			}

		}
		
		projectile.attack = level;
	}

	public void contactMonster(int i) {

		if (i != 999) {

			if (invincible == false && gp.monster[i].dying == false) {
				int damage = gp.monster[i].attack - defense;

				if (damage < 0) {
					damage = 0;

				}
				
				gp.playSE(11);
				life -= damage;
				if (life < 0) {
					life = 0;
				}
				invincible = true;
			}
		}
	}

	public void damageMonster(int i, int attack) {

		if (i != 999) {

			if (gp.monster[i].invincible == false) {

				gp.playSE(2);
				int damage = attack - gp.monster[i].defense;
				if (damage < 0) {
					damage = 0;
				}
				gp.monster[i].life -= damage;
				gp.ui.addMessage(damage + " damage");

				gp.monster[i].invincible = true;
				gp.monster[i].damageReaction();

				if (gp.monster[i].life <= 0) {

					exp += gp.monster[i].exp;
					checkLevelUp();
					gp.ui.addMessage("Killed the " + gp.monster[i].name);
					gp.monster[i].dying = true;

				}
			}
		}
	}

	public void checkLevelUp() {
		if (exp >= nextlevelExp) {
			level++;
			nextlevelExp = nextlevelExp * 2;
			maxLife += 2;
			strength++;
			dexterity++;
			attack = getAttack();
			defense = getDefense();
			gp.playSE(4);
			gp.ui.addMessage("Level up!");
			life = maxLife;

		}
	}

	public void pickUpObject(int i) {
		if (i != 999) {

			String objectName = gp.obj[i].name;

			if (inventory.size() != maxInventorySize) {

				switch (objectName) {
				case "Silver Chest":

					Entity blackSword = new OBJ_Sword_Black(gp);
					inventory.add(blackSword);
					gp.ui.addMessage("You got black sword");
					Entity blackShield = new OBJ_Shield_Black(gp);
					inventory.add(blackShield);
					gp.ui.addMessage("You got black shield");
					Entity healPotion = new OBJ_Potion_Heal(gp);
					inventory.add(healPotion);
					gp.ui.addMessage("You got heal potion");

					gp.playSE(8);
					gp.obj[i] = null;
					break;
				case "Golden Chest":

					Entity goldSword = new OBJ_Sword_Gold(gp);
					inventory.add(goldSword);
					gp.ui.addMessage("You got gold sword");
					Entity goldShield = new OBJ_Shield_Gold(gp);
					inventory.add(goldShield);
					gp.ui.addMessage("You got Gold shield");
					Entity speedPotion = new OBJ_Speed(gp);
					inventory.add(speedPotion);
					gp.ui.addMessage("You got speed potion");

					gp.playSE(8);
					gp.obj[i] = null;
					break;
				case "Diamond Chest":

					Entity diamondSword = new OBJ_Sword_Diamond(gp);
					inventory.add(diamondSword);
					gp.ui.addMessage("You got diamond sword");
					Entity diamondShield = new OBJ_Shield_Diamond(gp);
					inventory.add(diamondShield);
					gp.ui.addMessage("You got black shield");

					inventory.add(new OBJ_Slow_Potion(gp));
					gp.ui.addMessage("You got Stop-potion");

					gp.playSE(8);
					gp.obj[i] = null;
					break;

				case "Key":
					hasKey++;

					gp.ui.addMessage("You got a key");
					inventory.add(new OBJ_Key(gp));
					gp.playSE(9);

					gp.obj[i] = null;
					break;

				case "Door":
					if (hasKey > 0) {
						hasKey--;
						for (int idx = 0; idx < inventory.size(); ++idx) {
							if (inventory.get(idx).name == "Key") {
								inventory.remove(idx);
								gp.bossStartMove = true;
								break;
							}
						}
						gp.sound.setVolume(1f);
						gp.playSE(10);
						gp.ui.addMessage("You use the key");
						gp.obj[i] = null;
						break;
					} else {
						if (doorContextCounter < 180)
							doorContextCounter++;
						if (doorContextCounter >= 180) {
							gp.ui.addMessage("You need a key to open the door");
							doorContextCounter = 0;
							break;
						}
						break;
					}
				}
			}

		}
	}

	public void selectItem() {

		int itemIndex = gp.ui.getItemIndexOnSlot();

		if (itemIndex < inventory.size()) {

			Entity selectItem = inventory.get(itemIndex);

			if (selectItem.type == type_sword) {
				gp.playSE(7);
				currentWeapon = selectItem;
				attack = getAttack();
			}

			if (selectItem.type == type_shield) {
				gp.playSE(6);
				currentShield = selectItem;
				defense = getDefense();
			}

			if (selectItem.type == type_consumable) {

				selectItem.use(this);
				
				gp.playSE(5);
				inventory.remove(itemIndex);
			}
		}
	}

	public void draw(GraphicsContext gc) {
		// System.out.println("Draw at: " + x + ", " + y); // ตรวจสอบค่าตำแหน่ง
		// gc.setFill(Color.WHITE);
		// gc.fillRect(x, y, gp.tileSize, gp.tileSize);
		Image image = null;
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
				tempScreenY = screenY - gp.tileSize;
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
				tempScreenX = screenX - gp.tileSize;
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

		if (invincible == true) {
			gc.setGlobalAlpha(0.4);
		}

		if (image != null) {
			gc.drawImage(image, tempScreenX, tempScreenY);
		}
		if (immune) {
			gc.setStroke(Color.rgb(173, 216, 230, 0.5)); // สีฟ้าอ่อน + ความโปร่งใส 50%
			gc.setLineWidth(3);
			gc.strokeRoundRect(screenX, screenY, gp.tileSize, gp.tileSize, 15, 15);
		}

		// Reset alpha
		gc.setGlobalAlpha(1.0);
	}

	public void startManaRegen() {
		manaRegenTimer = new Timeline(new KeyFrame(Duration.seconds(20), e -> {
			if (mana < maxMana) {
				mana++;
			}
		}));
		manaRegenTimer.setCycleCount(Timeline.INDEFINITE);
		manaRegenTimer.play();
	}

}