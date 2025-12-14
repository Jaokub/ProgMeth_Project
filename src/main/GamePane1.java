package main;

import javafx.scene.canvas.Canvas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import path.PathFinder;
import tiles.TileManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import entity.Entity;
import entity.Player;
import javafx.application.*;

public class GamePane1 extends Pane implements Runnable {

	// screen
	final int originalTileSize = 16;
	final int scale = 3;

	public final int tileSize = originalTileSize * scale; // 48*48
	public final int maxScreenCol = 16;
	public final int maxScreenRow = 12;
	public final int SCREEN_WIDTH = tileSize * maxScreenCol; // 768 pixels
	public final int SCREEN_HEIGHT = tileSize * maxScreenRow; // 576 pixels

	// World settings
	public final int maxWorldCol = 50;
	public final int maxWorldRow = 50;
	public final int maxWorldWidth = tileSize * maxWorldCol;
	public final int maxWorldHeight = tileSize * maxWorldRow;

	// player's default position
	int playerX = 100;
	int playerY = 100;
	int playerSpeed = 4;

	// checkcollision
	public CollisionChecker checkCollis = new CollisionChecker(this);

	// GameState
	public int gameState;
	public final int titleState = 0;
	public final int playState = 1;
	public final int pauseState = 2;
	public final int showStatus = 3;
	public final int gameOverState = 4;
	public final int gameWinState = 5;

	// Sound
	public Sound sound = new Sound();

	// TIME TRACKING
	public long pauseStartTime = -1; // เวลาที่ pause ล่าสุด
	public long totalPauseDuration = 0; // เวลาทั้งหมดที่ pause ไว้

	public AssetSetter aSetter = new AssetSetter(this);

	public TileManager tileM = new TileManager(this);
	public KeyHandler keyH = new KeyHandler(this);
	Thread gameThread;
	public Entity obj[] = new Entity[10];
	Canvas canvas;
	public UI ui = new UI(this);
	public PathFinder pFinder = new PathFinder(this);
	public boolean bossStartMove = false;

	// ENTITY AND OBJECT
	public Player player = new Player(this, keyH);
	public Entity monster[] = new Entity[20];
	public ArrayList<Entity> projectileList = new ArrayList<Entity>();
	ArrayList<Entity> entityList = new ArrayList<Entity>();

	public GamePane1() {

		canvas = new Canvas(SCREEN_WIDTH, SCREEN_HEIGHT);
		this.getChildren().add(canvas);
		GraphicsContext gc = canvas.getGraphicsContext2D();
		gc.setImageSmoothing(false);

		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

		this.setFocusTraversable(true);
		this.setOnKeyPressed(event -> keyH.handleKeyPress(event));
		this.setOnKeyReleased(event -> keyH.handleKeyReleased(event));

		ui = new UI(this);
	}

	public void setUpGame() {
		aSetter.setMonster();
		aSetter.setObject();
		gameState = titleState;
		playMusic(1);

	}

	public void restart() {
		player.setDefaultValues();
		player.setItems();
		aSetter.setObject();
		aSetter.setMonster();

	}

	// FPS
	int FPS = 60;

	public void startGameThread() {
		setUpGame();
		gameThread = new Thread(this); // เริ่มต้น gameThread ด้วย run() ที่อยู่ในคลาสนี้
		gameThread.start();
	}

	public void run() {
		double drawInterval = 1000000000 / FPS;
		double nextTimeDraw = System.nanoTime() + drawInterval;

		while (true) {
			update();

			Platform.runLater(() -> render());
			try {
				double remainingTime = nextTimeDraw - System.nanoTime();
				remainingTime = remainingTime / 1000000;

				if (remainingTime < 0) {
					remainingTime = 0;
				}

				Thread.sleep((long) remainingTime);

				nextTimeDraw += drawInterval; // อัพเดตเวลาเพื่อให้คงที่ FPS

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public void update() {
		if (gameState == playState) {
			// PLAYER
			player.update();

			// MONSTER
			for (int i = 0; i < monster.length; i++) {
				if (monster[i] != null) {
					monster[i].update();

				}
			}
			for (int i = 0; i < projectileList.size(); i++) {
				if (projectileList.get(i) != null) {
					if (projectileList.get(i).alive == true) {
						projectileList.get(i).update();
					}
					if (projectileList.get(i).alive == false) {
						projectileList.remove(i);
					}
				}
			}
		}

	}

	public void render() {
		GraphicsContext gc = canvas.getGraphicsContext2D();

		// Set the background color to black
		gc.setFill(Color.BLACK);
		gc.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

		// Draw the player (white square)
		// gc.setFill(Color.WHITE);
		// gc.fillRect(playerX, playerY, tileSize, tileSize);

		// TITLE SCREEN

		if (gameState == titleState) {
			ui.draw(gc);
			ui.createSnowflakes(); // สร้างหิมะ
			ui.drawSnowflakes(gc);
		} else {
			// TILE
			tileM.draw(gc);

			// ADD ENTITIES TO THE LIST
			entityList.add(player);

			for (int i = 0; i < monster.length; i++) {
				if (monster[i] != null) {
					entityList.add(monster[i]);
				}
			}
			for (int i = 0; i < obj.length; ++i) {
				if (obj[i] != null) {
					entityList.add(obj[i]);
				}
			}

			for (int i = 0; i < projectileList.size(); ++i) {
				if (projectileList.get(i) != null) {
					entityList.add(projectileList.get(i));
				}
			}

			// SORT
			Collections.sort(entityList, new Comparator<Entity>() {

				@Override
				public int compare(Entity e1, Entity e2) {

					int result = Integer.compare(e1.worldY, e2.worldY);
					return result;
				}

			});

			// DRAW ENTITIES
			for (int i = 0; i < entityList.size(); i++) {
				entityList.get(i).draw(gc);
			}

			// EMPTY ENTITIES LIST
			entityList.clear();

			// UI
			ui.draw(gc);
		}
		if (gameState == pauseState) {
			ui.draw(gc);

		}
		if (gameState == showStatus) {
			ui.draw(gc);
		}
		if (gameState == gameOverState) {
			ui.draw(gc);
		}
		if (gameState == gameWinState) {
			ui.draw(gc);
		}
	}

	// playMusic
	public void playMusic(int i) {
		stopMusic();
		sound.setFile(i);
		sound.setVolume(0.5f);
		sound.play();
		sound.loop();
	}

	public void stopMusic() {
		sound.stop();
	}

	public void playSE(int i) {
		sound.setFile(i);
		sound.setVolume(0.75f);
		sound.play();

	}

}