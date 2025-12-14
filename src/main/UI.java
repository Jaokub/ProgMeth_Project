package main;

import java.util.ArrayList;

import entity.Entity;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;
import object.OBJ_Heart;
import object.OBJ_ManaCrystal;

public class UI {
	GamePane1 gp;
	GraphicsContext gc;
	Font font = FontLoader.loadPixelFont(45);
	Image heart_full, heart_half, heart_blank, crystal_full, crystal_blank;
	public int commandNumber = 0;

	ArrayList<String> message = new ArrayList<>();
	ArrayList<Integer> messageCounter = new ArrayList<>();

	public int slotCol = 0;
	public int slotRow = 0;
	

	public UI(GamePane1 gp) {
		this.gp = gp;

		// create hud object
		Entity heart = new OBJ_Heart(gp);
		heart_full = heart.image1;
		heart_half = heart.image2;
		heart_blank = heart.image3;
		Entity crystal = new OBJ_ManaCrystal(gp);
		crystal_full = crystal.image1;
		crystal_blank = crystal.image2;

	}

	public void draw(GraphicsContext gc) {
		this.gc = gc;

		gc.setFont(font);
		gc.setFill(Color.WHITE);
		// Title state
		if (gp.gameState == gp.titleState) {
			drawTitleScreen();
		}
		// Play state
		else if (gp.gameState == gp.playState) {
			drawPlayerLife();
			drawMessage();
		}
		// Pause state
		else if (gp.gameState == gp.pauseState) {
			drawPlayerLife();
			drawPauseScreen();
		}

		// character state
		else if (gp.gameState == gp.showStatus) {
			drawStatusScreen();
			drawInventory();
		}

		// GAME OVER STATE
		else if (gp.gameState == gp.gameOverState) {
			drawGameOverScreen();
		}

		// GAME WIN STATE
		else if (gp.gameState == gp.gameWinState) {
			drawGameWinScreen();
		}
	}

	public void drawGameWinScreen() {
		gc.setFill(Color.rgb(0, 0, 0, 0.25));
		gc.fillRect(0, 0, gp.SCREEN_WIDTH, gp.SCREEN_HEIGHT);

		double x;
		double y;
		String text;

		Font font = FontLoader.loadPixelFont(45);
		gc.setFont(font);

		text = "Game Win";
		x = getXforCenteredText(text, font);
		y = gp.tileSize * 3 + 20;

		// Shadow
		gc.setFill(Color.BLACK);
		gc.fillText(text, x, y);

		// Main
		gc.setFill(Color.WHITE);
		gc.fillText(text, x - 4, y - 4);

		// Restart
		font = FontLoader.loadPixelFont(30);
		gc.setFont(font);
		text = "Restart";
		x = getXforCenteredText(text, font);
		y += gp.tileSize * 4 + 20;
		gc.fillText(text, x, y);
		if (commandNumber == 0) {
			gc.fillText(">", x - 40, y);
		}

		// Quit
		text = "Quit";
		x = getXforCenteredText(text, font);
		y += 55;
		gc.fillText(text, x, y);
		if (commandNumber == 1) {
			gc.fillText(">", x - 40, y);
		}
	}

	public void drawGameOverScreen() {

		gc.setFill(Color.rgb(0, 0, 0, 0.25));
		gc.fillRect(0, 0, gp.SCREEN_WIDTH, gp.SCREEN_HEIGHT);

		double x;
		double y;
		String text;

		Font font = FontLoader.loadPixelFont(45);
		gc.setFont(font);

		text = "Game Over";
		x = getXforCenteredText(text, font);
		y = gp.tileSize * 3 + 20;

		// Shadow
		gc.setFill(Color.BLACK);
		gc.fillText(text, x, y);

		// Main
		gc.setFill(Color.WHITE);
		gc.fillText(text, x - 4, y - 4);

		// Restart
		font = FontLoader.loadPixelFont(30);
		gc.setFont(font);
		text = "Restart";
		x = getXforCenteredText(text, font);
		y += gp.tileSize * 4 + 20;
		gc.fillText(text, x, y);
		if (commandNumber == 0) {
			gc.fillText(">", x - 40, y);
		}

		// Quit
		text = "Quit";
		x = getXforCenteredText(text, font);
		y += 55;
		gc.fillText(text, x, y);
		if (commandNumber == 1) {
			gc.fillText(">", x - 40, y);
		}

	}

	public void addMessage(String text) {

		message.add(text);
		messageCounter.add(0);
	}

	public void drawMessage() {

		int messageX = gp.tileSize;
		int messageY = gp.tileSize * 4;
		Font pop = FontLoader.loadPixelFont(16);
		gc.setFont(pop);
		gc.setFill(Color.WHITE);

		for (int i = 0; i < message.size(); i++) {
			if (message.get(i) != null) {

				gc.fillText(message.get(i), messageX, messageY);

				int counter = messageCounter.get(i) + 1;
				messageCounter.set(i, counter);
				messageY += 50;

				if (messageCounter.get(i) > 180) {
					message.remove(i);
					messageCounter.remove(i);
				}

			}
		}
	}

	public void drawPlayerLife() {

		Image hpFrame = new Image("/UI/HpBarEmpty.png");
		Image hpBar = new Image("/UI/HpBarFull.png");

		double scaleFactor = 2.0;
		double barX = gp.tileSize / 2;
		double barY = gp.tileSize / 2;
		double barWidth = 128 * scaleFactor;
		double barHeight = 12 * scaleFactor;

		double currentHealth = Math.max(0, Math.min(gp.player.life, gp.player.maxLife));
		double healthWidth = Math.round((currentHealth / gp.player.maxLife) * barWidth);

		gc.drawImage(hpBar, 0, 0, healthWidth / scaleFactor, hpBar.getHeight(), barX - 3, barY, healthWidth + 3,
				barHeight);
		gc.drawImage(hpFrame, barX, barY, barWidth, barHeight);

		// Draw Max Mana
		double x = gp.tileSize / 4;
		double y = gp.tileSize * 1.25;
		double i = 0;
		double width = 4 * x;
		double height = y;

		while (i < gp.player.maxMana) {
			gc.drawImage(crystal_blank, x + 10, y, width, height);
			i++;
			x += 35;
		}

		// Draw Mana
		x = gp.tileSize / 4;
		y = gp.tileSize * 1.25;
		i = 0;
		while (i < gp.player.mana) {
			gc.drawImage(crystal_full, x + 10, y, width, height);
			i++;
			x += 35;
		}
	}

	public void drawTitleScreen() {

		/*
		 * gc.setFill(Color.rgb(70, 120, 80)); gc.fillRect(0, 0, gp.SCREEN_WIDTH,
		 * gp.SCREEN_HEIGHT);
		 * 
		 * // title Font font = FontLoader.loadPixelFont(45); gc.setFont(font); String
		 * text = "Boon And Friends"; double x = getXforCenteredText(text, font); double
		 * y = gp.tileSize * 3;
		 * 
		 * gc.setFill(Color.BLACK); gc.fillText(text, x + 5, y + 5);
		 * 
		 * gc.setFill(Color.WHITE); gc.fillText(text, x, y);
		 */
		gc.setFill(Color.rgb(0, 55, 38)); // สีพื้นหลังเขียว (สามารถเปลี่ยนเป็นสีแดงหรือเขียวเข้มก็ได้)
		gc.fillRect(0, 0, gp.SCREEN_WIDTH, gp.SCREEN_HEIGHT);

		// title
		Font font = FontLoader.loadPixelFont(45);
		gc.setFont(font);
		String text = "Santa Adventure";
		double x = getXforCenteredText(text, font);
		double y = gp.tileSize * 4;

		// ใช้สีแดงและทองให้เหมาะกับธีมคริสต์มาส
		gc.setFill(Color.rgb(255, 0, 0)); // สีแดงสำหรับเงา
		gc.fillText(text, x + 5, y + 5);

		gc.setFill(Color.rgb(255, 223, 0)); // สีทองสำหรับตัวหนังสือ
		gc.fillText(text, x, y);

		// menu

		// New Game
		text = "Start Game";
		font = FontLoader.loadPixelFont(35);
		gc.setFont(font);
		x = getXforCenteredText(text, font);
		y += gp.tileSize *2;
		gc.fillText(text, x, y+50);
		if (commandNumber == 0) {
			// gc.fillText(">", x - 40, y);
			Image snowflex = new Image("/UI/snowflex.png");
			gc.drawImage(snowflex, x - 64, y , 16 * 3, 16 * 3);
		}

		// Quit
		text = "Quit";
		font = FontLoader.loadPixelFont(35);
		gc.setFont(font);
		x = getXforCenteredText(text, font);
		y += gp.tileSize + 10;
		gc.fillText(text, x - 15, y+50);
		if (commandNumber == 1) {
			// gc.fillText(">", x - 55, y);
			Image snowflex = new Image("/UI/snowflex.png");
			gc.drawImage(snowflex, x - 79, y , 16 * 3, 16 * 3);
		}

	}

	public void drawPauseScreen() {

		font = FontLoader.loadPixelFont(35);
		gc.setFont(font);
		String text = "PAUSED";
		double x = getXforCenteredText(text, font);
		double y = gp.getHeight() / 2;

		gc.fillText(text, x, y);

		// Image Pause = new Image("/UI/Pause.png", gp.tileSize * 4, gp.tileSize * 2,
		// false, false);

		// double x = (gp.getWidth() - Pause.getWidth()) / 2;
		// double y = (gp.getHeight() - Pause.getHeight()) / 2;

		gc.setFill(new Color(173 / 255.0, 216 / 255.0, 230 / 255.0, 0.3));

		gc.fillRect(0, 0, gp.getWidth(), gp.getHeight());

	}

	public double getXforCenteredText(String text, Font font) {
		Text tempText = new Text(text);
		tempText.setFont(font);

		double textWidth = tempText.getLayoutBounds().getWidth();
		return (gp.SCREEN_WIDTH - textWidth) / 2;
	}

	public double getXforAlignToRightText(String text, int tailX) {
		Text tempText = new Text(text);
		tempText.setFont(font);
		tempText.setBoundsType(TextBoundsType.VISUAL);

		double textWidth = tempText.getBoundsInLocal().getWidth();
		double x = tailX - textWidth;

		return x;
	}

	public void drawStatusScreen() {

		// create a frame
		final int frameX = gp.tileSize;
		final int frameY = gp.tileSize;
		final int frameWidth = gp.tileSize * 5;
		final int frameHeight = gp.tileSize * 10;
		drawSubWindow(frameX, frameY, frameWidth, frameHeight);

		// Text
		gc.setFill(Color.web("4e2718"));
		font = FontLoader.loadPixelFont(15);
		gc.setFont(font);

		int textX = frameX + 20;
		int textY = frameY + gp.tileSize;
		final int lineHeight = 37;

		// NAMES
		gc.fillText("Level", textX, textY);
		textY += lineHeight;
		gc.fillText("Life", textX, textY);
		textY += lineHeight;
		gc.fillText("Mana", textX, textY);
		textY += lineHeight;
		gc.fillText("Strength", textX, textY);
		textY += lineHeight;
		gc.fillText("Dexterity", textX, textY);
		textY += lineHeight;
		gc.fillText("Attack", textX, textY);
		textY += lineHeight;
		gc.fillText("Defense", textX, textY);
		textY += lineHeight;
		gc.fillText("Exp", textX, textY);
		textY += lineHeight;
		gc.fillText("NextLevel", textX, textY);
		textY += lineHeight;
		gc.fillText("Weapon", textX, textY);
		textY += lineHeight + 20;
		gc.fillText("Shield", textX, textY);
		textY += lineHeight;
		// reset
		textY = frameY + gp.tileSize;
		int tailX = (frameX + frameWidth) - 30;
		// values

		String value;

		value = String.valueOf(gp.player.level);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.life + "/" + gp.player.maxLife);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.mana + "/" + gp.player.maxMana);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.strength);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.dexterity);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.attack);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.defense);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);
		textY += lineHeight;
		value = String.valueOf(gp.player.exp);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);

		textY += lineHeight;
		value = String.valueOf(gp.player.nextlevelExp);
		textX = (int) getXforAlignToRightText(value, tailX);
		gc.fillText(value, textX, textY);

		gc.drawImage(gp.player.currentWeapon.item, tailX - gp.tileSize, textY);
		textY += gp.tileSize + 10;
		gc.drawImage(gp.player.currentShield.item, tailX - gp.tileSize, textY);

	}

	public void drawInventory() {
		int frameX = gp.tileSize * 9;
		int frameY = gp.tileSize;
		int frameWidth = gp.tileSize * 6;
		int frameHeight = gp.tileSize * 5;
		drawSubWindow(frameX, frameY, frameWidth, frameHeight);

		// slot
		final int slotXstart = frameX + 20;
		final int slotYstart = frameY + 20;
		int slotX = slotXstart;
		int slotY = slotYstart;
		int slotSize = gp.tileSize + 3;

		// DRAW PLAYER'S ITEMS
		for (int i = 0; i < gp.player.inventory.size(); i++) {

			// EQUIP CURSOR
			if (gp.player.inventory.get(i) == gp.player.currentWeapon
					|| gp.player.inventory.get(i) == gp.player.currentShield) {
				gc.setFill(Color.web("#a11029"));
				gc.fillRoundRect(slotX, slotY, gp.tileSize, gp.tileSize, 10, 10);
			}

			gc.drawImage(gp.player.inventory.get(i).item, slotX, slotY);
			slotX += slotSize;
			if (i == 4 || i == 9 || i == 14) {
				slotX = slotXstart;
				slotY += slotSize;

			}
		}

		// cursor
		int cursorX = slotXstart + (slotSize * slotCol);
		int cursorY = slotYstart + (slotSize * slotRow);
		int cursorWidth = gp.tileSize;
		int cursorHeight = gp.tileSize;
		// DRAW CURSOR

		gc.setStroke(Color.WHITE);
		gc.setLineWidth(3);
		gc.strokeRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);

		// DESCRIPTION FRAME
		int dFrameX = frameX;
		int dFrameY = frameY + frameHeight;
		int dFrameWidth = frameWidth;
		int dFrameHeight = gp.tileSize * 3;

		// DRAW DESCRIPTION TEXT
		int textX = dFrameX + 20;
		int textY = dFrameY + gp.tileSize;
		font = FontLoader.loadPixelFont(15);
		gc.setFont(font);

		int itemIndex = getItemIndexOnSlot();
		if (itemIndex < gp.player.inventory.size()) {

			drawSubWindow(dFrameX, dFrameY, dFrameWidth, dFrameHeight);

			for (String line : gp.player.inventory.get(itemIndex).description.split("\n")) {
				gc.fillText(line, textX, textY);
				textY += 32;
			}
		}

	}

	public int getItemIndexOnSlot() {
		int itemIndex = slotCol + slotRow * 5;
		return itemIndex;
	}

	public void drawSubWindow(int x, int y, int width, int height) {
		Image inventoryImage = new Image("/UI/Inventory.png");
		gc.drawImage(inventoryImage, x, y, width, height);

	}

	// snow
	class Snowflake {
		double x, y;
		double speed;

		public Snowflake(double x, double y, double speed) {
			this.x = x;
			this.y = y;
			this.speed = speed;
		}

		// เมธอดเพื่ออัปเดตตำแหน่งหิมะ
		public void update() {
			this.y += speed;
			if (this.y > gp.SCREEN_HEIGHT) {
				this.y = 0; // รีเซ็ตตำแหน่งหิมะที่ตกถึงพื้น
				this.x = Math.random() * gp.SCREEN_WIDTH; // เปลี่ยนตำแหน่ง x ใหม่
			}
		}
	}

	// สร้างหิมะใหม่
	ArrayList<Snowflake> snowflakes = new ArrayList<>();

	public void createSnowflakes() {
		for (int i = 0; i <= 0; i++) { // จำนวนหิมะ
			double x = Math.random() * gp.SCREEN_WIDTH;
			double y = Math.random() * gp.SCREEN_HEIGHT;
			double speed = 0.5 + Math.random() * 0.5; // ความเร็วของหิมะ (ค่าที่ต่ำทำให้ตกช้า)
			snowflakes.add(new Snowflake(x, y, speed));
		}
	}

	// วาดหิมะ
	public void drawSnowflakes(GraphicsContext gc) {
		Image snowflake = new Image("/UI/snowflex2.png");
		for (Snowflake snow : snowflakes) {
			snow.update();
			gc.drawImage(snowflake, snow.x, snow.y, 32, 32); // วาดหิมะ
		}
	}

}
