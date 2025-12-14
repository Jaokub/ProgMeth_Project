package tiles;

import java.io.BufferedReader;

import java.io.InputStream;
import java.io.InputStreamReader;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import main.GamePane1;

public class TileManager {

	GamePane1 gp;
	public Tile[] tile;
	public int mapTileNum[][];

	public TileManager(GamePane1 gp) {
		this.gp = gp;

		tile = new Tile[60];
		mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];
		getTileImage();
		loadMap();

	}

	public void getTileImage() {// did not add tile pic yet
		try {
			tile[0] = new Tile();
			tile[0].image = new Image("/tile/tile1.png");

			tile[1] = new Tile();
			tile[1].image = new Image("/tile/classroomtile.png");
			tile[1].collision = true;

			tile[2] = new Tile();
			tile[2].image = new Image("/tile/Table.png");

			tile[3] = new Tile();
			tile[3].image = new Image("/tile/Chair02.png");
			tile[3].collision = true;

			tile[4] = new Tile();
			tile[4].image = new Image("/tile/grass01.png");

			tile[5] = new Tile();
			tile[5].image = new Image("/tile/grass00.png");

			tile[6] = new Tile();
			tile[6].image = new Image("/tile/treenewest2.png");
			tile[6].collision = true;

			tile[7] = new Tile();
			tile[7].image = new Image("/tile/water01.png");
			tile[7].collision = true;

			tile[8] = new Tile();
			tile[8].image = new Image("/tile/water01.png");
			tile[8].collision = true;

			tile[9] = new Tile();
			tile[9].image = new Image("/tile/HorizontalPath.png");

			tile[10] = new Tile();
			tile[10].image = new Image("/tile/centerPath.png");

			tile[11] = new Tile();
			tile[11].image = new Image("/tile/waterwithgrass.png");
			tile[11].collision = true;

			tile[12] = new Tile();
			tile[12].image = new Image("/tile/water.png");
			tile[12].collision = true;

			tile[13] = new Tile();
			tile[13].image = new Image("/tile/bush.png");
			tile[13].collision = true;

			tile[14] = new Tile();
			tile[14].image = new Image("/tile/horwaterwithgrass.png");
			tile[14].collision = true;

			tile[15] = new Tile();
			tile[15].image = new Image("/tile/mirrorhorwaterwithgrass.png");
			tile[15].collision = true;

			tile[16] = new Tile();
			tile[16].image = new Image("/tile/connerwaterwithgrass01.png");
			tile[16].collision = true;

			tile[17] = new Tile();
			tile[17].image = new Image("/tile/connerwaterwithgrass02.png");
			tile[17].collision = true;

			tile[18] = new Tile();
			tile[18].image = new Image("/tile/waterlowwer.png");
			tile[18].collision = true;

			tile[19] = new Tile();
			tile[19].image = new Image("/tile/connerwithgrass03.png");
			tile[19].collision = true;

			tile[20] = new Tile();
			tile[20].image = new Image("/tile/connerwithgrass04.png");
			tile[20].collision = true;

			tile[21] = new Tile();
			tile[21].image = new Image("/tile/doorclose.png");
			tile[21].collision = true;

			tile[22] = new Tile();
			tile[22].image = new Image("/tile/snow.png");

			tile[23] = new Tile();
			tile[23].image = new Image("/tile/snowtreet.png");
			tile[23].collision = true;

			tile[24] = new Tile();
			tile[24].image = new Image("/tile/road00.png");

			tile[25] = new Tile();
			tile[25].image = new Image("/tile/road01.png");

			tile[26] = new Tile();
			tile[26].image = new Image("/tile/road02.png");

			tile[27] = new Tile();
			tile[27].image = new Image("/tile/road03.png");

			tile[28] = new Tile();
			tile[28].image = new Image("/tile/road04.png");

			tile[29] = new Tile();
			tile[29].image = new Image("/tile/road05.png");

			tile[30] = new Tile();
			tile[30].image = new Image("/tile/road06.png");

			tile[31] = new Tile();
			tile[31].image = new Image("/tile/road07.png");

			tile[32] = new Tile();
			tile[32].image = new Image("/tile/road08.png");

			tile[33] = new Tile();
			tile[33].image = new Image("/tile/road09.png");

			tile[34] = new Tile();
			tile[34].image = new Image("/tile/road10.png");

			tile[35] = new Tile();
			tile[35].image = new Image("/tile/road11.png");

			tile[36] = new Tile();
			tile[36].image = new Image("/tile/road12.png");

			tile[37] = new Tile();
			tile[37].image = new Image("/tile/tilecombine1.png");

			tile[38] = new Tile();
			tile[38].image = new Image("/tile/snowtile.png");

			tile[39] = new Tile();
			tile[39].image = new Image("/tile/road02-snow.png");

			tile[40] = new Tile();
			tile[40].image = new Image("/tile/road07-snow.png");

			tile[41] = new Tile();
			tile[41].image = new Image("/tile/tilecombine2.png");

			tile[42] = new Tile();
			tile[42].image = new Image("/tile/tilecombine3.png");

			tile[43] = new Tile();
			tile[43].image = new Image("/tile/treehalfsnow.png");

			tile[44] = new Tile();
			tile[44].image = new Image("/tile/road04-snow.png");

			tile[45] = new Tile();
			tile[45].image = new Image("/tile/road05-snow.png");

			tile[46] = new Tile();
			tile[46].image = new Image("/tile/road08-snow.png");

			tile[47] = new Tile();
			tile[47].image = new Image("/tile/road12-snow.png");

			tile[48] = new Tile();
			tile[48].image = new Image("/tile/road03-snow.png");

			tile[49] = new Tile();
			tile[49].image = new Image("/tile/road10-snow.png");

			tile[50] = new Tile();
			tile[50].image = new Image("/tile/snow-export.png");

		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}
	}

	public void loadMap() {
		try {
			InputStream is = getClass().getResourceAsStream("/maps/World03.txt");

			BufferedReader br = new BufferedReader(new InputStreamReader(is));

			int col = 0;
			int row = 0;

			while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
				String line = br.readLine();
				while (col < gp.maxWorldCol) {
					String numbers[] = line.split("\\s+");

					int num = Integer.parseInt(numbers[col]);

					mapTileNum[col][row] = num;
					col++;
				}
				if (col == gp.maxWorldCol) {
					col = 0;
					row++;
				}

			}
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void draw(GraphicsContext gc) {
		int worldCol = 0;
		int worldRow = 0;

		while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

			int tileNum = mapTileNum[worldCol][worldRow];

			int worldX = worldCol * gp.tileSize;
			int worldY = worldRow * gp.tileSize;
			int screenX = worldX - gp.player.worldX + gp.player.screenX;
			int screenY = worldY - gp.player.worldY + gp.player.screenY;

			if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
					&& worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
					&& worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
					&& worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

				gc.drawImage(tile[tileNum].image, screenX, screenY, gp.tileSize, gp.tileSize);
			}

			worldCol++;

			if (worldCol == gp.maxWorldCol) {
				worldCol = 0;
				worldRow++;

			}
		}
	}
}