package tile;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {
    GamePanel gp;
    public Tile[] tile;
    public int[][] mapTileNum;

    public  TileManager(GamePanel gp) {
        this.gp = gp;

        tile = new Tile[10];

        getTileImage();
        loadMap();
    }

    public void getTileImage() {
        try {
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getClassLoader().getResourceAsStream("tiles/bg.png"));

            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getClassLoader().getResourceAsStream("tiles/floor.png"));

            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getClassLoader().getResourceAsStream("tiles/wallLeft.png"));

            tile[3] = new Tile();
            tile[3].image = ImageIO.read(getClass().getClassLoader().getResourceAsStream("tiles/wallRight.png"));

            tile[4] = new Tile();
            tile[4].image = ImageIO.read(getClass().getClassLoader().getResourceAsStream("tiles/black.png"));
            tile[4].collision = true;
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap() {
        try {
            InputStream isM = getClass().getClassLoader().getResourceAsStream("maps/map01.txt");
            BufferedReader brM = new BufferedReader(new InputStreamReader(isM));
            InputStream is = getClass().getClassLoader().getResourceAsStream("maps/map01.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line;
            String[] numbers;

            int mapMaxRows = 0;
            int mapMaxCols = 0;

            int row = 0;
            int col = 0;

            line = brM.readLine();
            numbers = line.split(" ");
            mapMaxCols = numbers.length;
            while(line != null) {
                mapMaxRows ++;
                line = brM.readLine();
            }
            mapTileNum = new int[mapMaxRows][mapMaxCols];

            line = br.readLine();
            while(line != null) {
                numbers = line.split(" ");;

                for(col = 0; col < numbers.length; col ++) {
                    int num = Integer.parseInt(numbers[col]);

                    mapTileNum[row][col] = num;
                }
                line = br.readLine();
                row ++;
            }
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {
        int col;
        int row;

        for(row = 0; row < mapTileNum.length; row ++) {
            for (col = 0; col < mapTileNum[row].length; col++) {
                g2.drawImage(tile[mapTileNum[row][col]].image, gp.tileSize * col + gp.player.screenX - gp.player.worldX, gp.tileSize * row + gp.player.screenY - gp.player.worldY, gp.tileSize, gp.tileSize, null);
            }
        }
    }
}
