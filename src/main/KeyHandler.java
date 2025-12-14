package main;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyHandler {

	GamePane1 gp;
	public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed, shotKeyPressed;

	// DEBUG
	public boolean godModeOn = false;

	public KeyHandler(GamePane1 gp) {
		this.gp = gp;
	}

	public void handleKeyPress(KeyEvent event) {

		// TITLE STATE
		if (gp.gameState == gp.titleState) {
			if (event.getCode() == KeyCode.W) {
				gp.ui.commandNumber--;
				if (gp.ui.commandNumber < 0) {
					gp.ui.commandNumber = 1;
				}
				gp.playSE(12);
			}
			if (event.getCode() == KeyCode.S) {
				gp.ui.commandNumber++;
				if (gp.ui.commandNumber > 1) {
					gp.ui.commandNumber = 0;
				}
				gp.playSE(12);
			}
			if (event.getCode() == KeyCode.ENTER) {
				if (gp.ui.commandNumber == 0) {
					gp.gameState = gp.playState;
				}
				if (gp.ui.commandNumber == 1) {
					System.exit(0);
				}
			}
		}

		// PLAY STATE
		else if (gp.gameState == gp.playState) {
			if (event.getCode() == KeyCode.W) {
				upPressed = true;
			}
			else if (event.getCode() == KeyCode.D) {
				rightPressed = true;
			}
			else if (event.getCode() == KeyCode.S) {
				downPressed = true;
			}
			else if (event.getCode() == KeyCode.A) {
				leftPressed = true;
			}
			else if (event.getCode() == KeyCode.P) {
				gp.gameState = gp.pauseState;
				gp.pauseStartTime = System.currentTimeMillis();
			}
			else if (event.getCode() == KeyCode.ENTER) {
				enterPressed = true;

			}
			else if (event.getCode() == KeyCode.TAB) {
				gp.gameState = gp.showStatus;
				gp.pauseStartTime = System.currentTimeMillis();
			}
			else if (event.getCode() == KeyCode.F) {
				shotKeyPressed = true;
			}

			// DEBUG
			else if (event.getCode() == KeyCode.G) {
				if (godModeOn == false) {
					godModeOn = true;
				} else if (godModeOn == true) {
					godModeOn = false;
				}
			}
		}
		
		// PAUSE STATE
		else if (gp.gameState == gp.pauseState) {
			if (event.getCode() == KeyCode.P) {
				gp.gameState = gp.playState;

				// คำนวณเวลาที่ pause และบันทึกใน `totalPauseDuration`
				if (gp.pauseStartTime != -1) {
					gp.totalPauseDuration += System.currentTimeMillis() - gp.pauseStartTime;
					gp.pauseStartTime = -1; // รีเซ็ตค่า
				}
			}
		}
		
		// CHARACTER STATE
		else if (gp.gameState == gp.showStatus) {
			if (event.getCode() == KeyCode.TAB) {
				gp.gameState = gp.playState;
				if (gp.pauseStartTime != -1) {
					gp.totalPauseDuration += System.currentTimeMillis() - gp.pauseStartTime;
					gp.pauseStartTime = -1;
				}
			}
			if (event.getCode() == KeyCode.W) {
				if (gp.ui.slotRow != 0) {
					gp.ui.slotRow--;
				}
			}
			if (event.getCode() == KeyCode.S) {
				if (gp.ui.slotRow != 3) {
					gp.ui.slotRow++;
				}
			}
			if (event.getCode() == KeyCode.A) {
				if (gp.ui.slotCol != 0) {
					gp.ui.slotCol--;
				}
			}
			if (event.getCode() == KeyCode.D) {
				if (gp.ui.slotCol != 4) {
					gp.ui.slotCol++;
				}
			}
			if (event.getCode() == KeyCode.ENTER) {
				gp.player.selectItem();
			}
		}
		
		// GAMAE OVER STATE
		else if (gp.gameState == gp.gameOverState) {
			if (event.getCode() == KeyCode.W) {
				gp.ui.commandNumber--;
				if (gp.ui.commandNumber < 0) {
					gp.ui.commandNumber = 1;
				}
				gp.playSE(12);
			}
			if (event.getCode() == KeyCode.S) {
				gp.ui.commandNumber++;
				if (gp.ui.commandNumber > 1) {
					gp.ui.commandNumber = 0;
				}
				gp.playSE(12);
			}
			if (event.getCode() == KeyCode.ENTER) {
				if (gp.ui.commandNumber == 0) {
					gp.restart();	
					gp.gameState = gp.playState;
				}
				if (gp.ui.commandNumber == 1) {
					System.exit(0);
				}
			}
		}
		
		// GAMAE WIN STATE
		else if (gp.gameState == gp.gameWinState) {
			if (event.getCode() == KeyCode.W) {
				gp.ui.commandNumber--;
				if (gp.ui.commandNumber < 0) {
					gp.ui.commandNumber = 1;
				}
				gp.playSE(12);
			}
			if (event.getCode() == KeyCode.S) {
				gp.ui.commandNumber++;
				if (gp.ui.commandNumber > 1) {
					gp.ui.commandNumber = 0;
				}
				gp.playSE(12);
			}
			if (event.getCode() == KeyCode.ENTER) {
				if (gp.ui.commandNumber == 0) {
					gp.restart();
					gp.gameState = gp.playState;
				}
				if (gp.ui.commandNumber == 1) {
					System.exit(0);
				}
			}
		}

	}

	public void handleKeyReleased(KeyEvent event) {

		if (event.getCode() == KeyCode.W) {
			upPressed = false;
		}
		if (event.getCode() == KeyCode.D) {
			rightPressed = false;
		}
		if (event.getCode() == KeyCode.S) {
			downPressed = false;
		}
		if (event.getCode() == KeyCode.A) {
			leftPressed = false;
		}
		if (event.getCode() == KeyCode.ENTER) {
			enterPressed = false;
		}
		if (event.getCode() == KeyCode.F) {
			shotKeyPressed = false;
		}

	}

}
