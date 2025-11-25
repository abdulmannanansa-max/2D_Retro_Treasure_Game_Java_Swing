package Tile;

import Main.GamePanel;
import Main.UtilityTools;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {

    GamePanel gamePanel;
    public Tile[] tile;
    public int mapTileNum[][];

    public TileManager(GamePanel gamePanel){

        this.gamePanel = gamePanel;

        tile = new Tile[10];

        mapTileNum = new int[gamePanel.maxWorldCol][gamePanel.maxWorldRow];

        getTileImage();
        loadMap("/maps/world01.txt");
    }

    public void getTileImage() {

        setUp(0, "grass", false);
        setUp(1, "wall", true);
        setUp(2, "water", true);
        setUp(3, "earth", false);
        setUp(4, "tree", true);
        setUp(5, "sand", false);

    }
    public void setUp(int i, String imageName, boolean collision){

        UtilityTools utilityTools = new UtilityTools();

        try{
            tile[i] = new Tile();
            tile[i].image = ImageIO.read(getClass().getResourceAsStream("/Tiles/"+imageName+".png"));
            tile[i].image = utilityTools.scaleImage(tile[i].image,gamePanel.tileSize, gamePanel.tileSize);
            tile[i].collision = collision;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath){
        try {
            InputStream inputStream = getClass().getResourceAsStream(filePath);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

            int row = 0;

            while (row < gamePanel.maxWorldRow){
                String line = bufferedReader.readLine();

                String numbers[] = line.split(" ");
                for (int col = 0; col < gamePanel.maxWorldCol; col++) {
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[col][row] = num;
                }
                row++;
            }
            bufferedReader.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics2D g2){

        /*g2.drawImage(tile[0].image,0,0,gamePanel.tileSize,gamePanel.tileSize,null);
        g2.drawImage(tile[1].image,48,0,gamePanel.tileSize,gamePanel.tileSize,null);
        g2.drawImage(tile[2].image,96,0,gamePanel.tileSize,gamePanel.tileSize,null);*/

        int worldCol = 0;
        int worldRow = 0;
//        int x = 0;
//        int y = 0;

        while (worldCol < gamePanel.maxWorldCol && worldRow < gamePanel.maxWorldRow){

            int tileNum = mapTileNum[worldCol][worldRow];

            int worldX = worldCol * gamePanel.tileSize;
            int worldY = worldRow * gamePanel.tileSize;

            int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
            int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

            if (worldX + gamePanel.tileSize> gamePanel.player.worldX - gamePanel.player.screenX
                && worldX - gamePanel.tileSize < gamePanel.player.worldX + gamePanel.player.screenX
                && worldY + gamePanel.tileSize > gamePanel.player.worldY - gamePanel.player.screenY
                && worldY - gamePanel.tileSize < gamePanel.player.worldY + gamePanel.player.screenY) {

                g2.drawImage(tile[tileNum].image,screenX,screenY,null);

            }
            worldCol++;


            if (worldCol == gamePanel.maxWorldCol) {
                worldCol = 0;

                worldRow++;

            }
        }
    }
}
