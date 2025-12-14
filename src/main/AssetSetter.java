package main;

import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import monster.MON_Elf;
import monster.MON_FireMonster;
import monster.MON_RedSlime;
import monster.MON_SnowMonster;
import object.OBJ_ChestDiamond;
import object.OBJ_ChestGold;
import object.OBJ_ChestSilver;
import object.OBJ_Door;
import object.OBJ_Key;

public class AssetSetter {
	// gamepanel
	GamePane1 gp;

	public AssetSetter(GamePane1 gp) {
		this.gp = gp;
	}

	public void setMonster() {

		int[][] monsterSpawn = { { 12, 34 }, { 16, 43 }, { 23, 38 }, { 7, 19 }, { 11, 27 }, { 18, 20 }, { 42, 14 },
				{ 46, 18 }, { 42, 22 }, { 11, 5 } };

		for (int i = 0; i < monsterSpawn.length; i++) {
			if (i < 3) {
				gp.monster[i] = new MON_RedSlime(gp, gp.tileSize * monsterSpawn[i][0],
						gp.tileSize * monsterSpawn[i][1]);
			} else if (i >= 3 && i < 6) {
				gp.monster[i] = new MON_FireMonster(gp, gp.tileSize * monsterSpawn[i][0],
						gp.tileSize * monsterSpawn[i][1]);
			} else if (i >= 6 && i < 9) {
				gp.monster[i] = new MON_SnowMonster(gp, gp.tileSize * monsterSpawn[i][0],
						gp.tileSize * monsterSpawn[i][1]);
			} else if (i == 9) {
				gp.monster[i] = new MON_Elf(gp, gp.tileSize * monsterSpawn[i][0],
						gp.tileSize * monsterSpawn[i][1]);
			}
		}
	}

	public int[][] readMapFromFile() {
		List<int[]> map = new ArrayList<>();
		try {
			InputStream is = getClass().getResourceAsStream("/maps/World03.txt");
			BufferedReader br = new BufferedReader(new InputStreamReader(is));
			String line;

			while ((line = br.readLine()) != null) {
				// Skip empty lines
				if (line.trim().isEmpty()) {
					continue;
				}

				// Split by space and filter out any empty parts
				String[] parts = line.split("\\s+");

				// Check and process each part to handle empty strings
				int[] row = Arrays.stream(parts).filter(str -> !str.isEmpty()) // Skip empty strings
						.mapToInt(Integer::parseInt) // Convert to integers
						.toArray();

				map.add(row);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return map.toArray(new int[0][]);
	}

	public List<int[]> getRandomSpawnPointsZone1(int[][] map, int count) {
		List<int[]> validPositions = new ArrayList<>();
		
		for (int y = 0; y < map.length; y++) {
			for (int x = 0; x < map[y].length; x++) {
				if (y >= 32 && x <= 25 && map[y][x] != 6 && map[y][x] != 43) { // Only consider
																										// grass (0)
					validPositions.add(new int[] { y, x });
				}
			}
		}

		List<int[]> spawnPoints = new ArrayList<>();
		Random rand = new Random();

		if (validPositions.size() < count) {
			count = validPositions.size(); // Avoid index errors if not enough valid tiles
		}

		while (spawnPoints.size() < count) {
			int index = rand.nextInt(validPositions.size());
			spawnPoints.add(validPositions.remove(index)); // Remove to prevent duplicates
		}

		return spawnPoints;
	}
	
	public List<int[]> getRandomSpawnPointsZone2(int[][] map, int count) {
		List<int[]> validPositions = new ArrayList<>();
		
		for (int y = 0; y < map.length; y++) {
			for (int x = 0; x < map[y].length; x++) {
				if (y < 32 && y >= 13 && x >= 36 && map[y][x] != 23) { // Only consider
																										// grass (0)
					validPositions.add(new int[] { y, x });
				}
			}
		}

		List<int[]> spawnPoints = new ArrayList<>();
		Random rand = new Random();

		if (validPositions.size() < count) {
			count = validPositions.size(); // Avoid index errors if not enough valid tiles
		}

		while (spawnPoints.size() < count) {
			int index = rand.nextInt(validPositions.size());
			spawnPoints.add(validPositions.remove(index)); // Remove to prevent duplicates
		}

		return spawnPoints;
	}

	public void setObject() {
		// set object position
		int[][] map = readMapFromFile();
		List<int[]> pos1 = getRandomSpawnPointsZone1(map, 2);
		List<int[]> pos2 = getRandomSpawnPointsZone2(map, 2);
		for (int i = 0; i < 2; ++i) {
			System.out.println("X1 = " + pos1.get(i)[1]);
			System.out.println("Y1 = " + pos1.get(i)[0]);
		}
		for (int i = 0; i < 2; ++i) {
			System.out.println("X2 = " + pos2.get(i)[1]);
			System.out.println("Y2 = " + pos2.get(i)[0]);
		}

		gp.obj[0] = new OBJ_ChestSilver(gp);
		gp.obj[0].worldX = pos1.get(0)[1] * gp.tileSize;
		gp.obj[0].worldY = pos1.get(0)[0] * gp.tileSize;

		gp.obj[1] = new OBJ_ChestGold(gp);
		gp.obj[1].worldX = pos2.get(0)[1] * gp.tileSize;
		gp.obj[1].worldY = pos2.get(0)[0] * gp.tileSize;

		gp.obj[2] = new OBJ_ChestDiamond(gp);
		gp.obj[2].worldX = 4 * gp.tileSize;
		gp.obj[2].worldY = 19 * gp.tileSize;

		//gp.obj[3] = new OBJ_ChestDiamond(gp);
		//gp.obj[3].worldX = 20 * gp.tileSize;
		//gp.obj[3].worldY = 40 * gp.tileSize;

		gp.obj[4] = new OBJ_Key(gp);
		gp.obj[4].worldX = 42* gp.tileSize;
		gp.obj[4].worldY = 43* gp.tileSize;
		
		gp.obj[5] = new OBJ_Door(gp);
		gp.obj[5].worldX = 21 * gp.tileSize;
		gp.obj[5].worldY = 6 * gp.tileSize;
		
		
	}
}