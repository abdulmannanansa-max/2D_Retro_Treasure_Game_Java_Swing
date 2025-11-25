package Entity;

import Main.GamePanel;
import Main.KeyHandler;
import Main.UtilityTools;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity{
    GamePanel gamePanel;
    KeyHandler keyHandler;

    public final int screenX;
    public final int screenY;
    private int standCounter;

    public int hasKey = 0;

    public Player(GamePanel gamePanel, KeyHandler keyHandler) {
        this.gamePanel = gamePanel;
        this.keyHandler = keyHandler;

        screenX = (gamePanel.screenWidth/2) - (gamePanel.tileSize/2);
        screenY = (gamePanel.screenWeight/2) - (gamePanel.tileSize/2);

        solidArea = new Rectangle(8,16,32,32);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues(){

        worldX = gamePanel.tileSize * 23;
        worldY = gamePanel.tileSize * 21;
        speed = 4;
        direction = "down";
    }

    public void getPlayerImage(){

        up1 = setUp("boy_up_1");
        up2 = setUp("boy_up_2");
        down1 = setUp("boy_down_1");
        down2 = setUp("boy_down_2");
        left1 = setUp("boy_left_1");
        left2 = setUp("boy_left_2");
        right1 = setUp("boy_right_1");
        right2 = setUp("boy_right_2");
    }
    
    public BufferedImage setUp(String imageName){
        UtilityTools utilityTools = new UtilityTools();
        BufferedImage image = null;
        
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/Resource/Player/"+imageName+".png"));
            image = utilityTools.scaleImage(image,gamePanel.tileSize,gamePanel.tileSize);
            
            
        }catch (IOException e){
            e.printStackTrace();
        }

        return image;
    }

    public void draw(Graphics2D g2){
        /*g2.setColor(Color.WHITE);
        g2.fillRect(x,worldY,gamePanel.tileSize, gamePanel.tileSize);*/

        BufferedImage image = null;

        switch (direction){

            case "up":
                if (spriteNumber == 1) {
                    image = up1;
                }
                if (spriteNumber == 2) {
                    image = up2;
                }
                break;

            case "down":

                if (spriteNumber == 1) {
                    image = down1;
                }
                if (spriteNumber == 2) {
                    image = down2;
                }
                break;

            case "left":
                if (spriteNumber == 1) {
                    image = left1;
                }
                if (spriteNumber == 2) {
                    image = left2;
                }
                break;

            case "right":
                if (spriteNumber == 1) {
                    image = right1;
                }
                if (spriteNumber == 2) {
                    image = right2;
                }
                break;
        }

        g2.drawImage(image, screenX, screenY,null);
    }

    public void update(){
        if (keyHandler.upPressed || keyHandler.downPressed || keyHandler.leftPressed || keyHandler.rightPressed) {

            if (keyHandler.upPressed) {
                direction = "up";

            } else if (keyHandler.downPressed) {
                direction = "down";

            } else if (keyHandler.leftPressed) {
                direction = "left";

            } else if (keyHandler.rightPressed) {
                direction = "right";
            }

            // Check collision
            collisionOn = false;
            gamePanel.collisionChecker.checkTile(this);

            // check object collision
            int objectIndex = gamePanel.collisionChecker.checkObject(this,true);
            pickObject(objectIndex);

            if (!collisionOn) {
                switch (direction) {
                    case "up": worldY -= speed; break;
                    case "down": worldY += speed; break;
                    case "left": worldX -= speed; break;
                    case "right": worldX += speed; break;
                }
            }

            // Animation
            spriteCounter++;
            if (spriteCounter > 15) {
                spriteNumber = (spriteNumber == 1) ? 2 : 1;

                spriteCounter = 0;
            }
        }
        else {
            standCounter++;

            if (standCounter == 20) {
                spriteNumber = 1;
                standCounter = 0;
            }
        }
    }

    public void pickObject(int i){

        if (i != 999) {
            String objectName = gamePanel.object[i].name;

            switch (objectName){

                case "Key":
                    gamePanel.playSE(1);
                    hasKey++;
                    gamePanel.object[i] = null;

                    gamePanel.ui.showMessage("YOU GOT A KEY!");
                    System.out.println("Key "+hasKey);
                    break;

                case "Door":
                    if(hasKey > 0){
                        gamePanel.playSE(2);
                        gamePanel.object[i] = null;
                        gamePanel.ui.showMessage("YOU OPENED THE DOOR!");
                        hasKey--;
                    }
                    else {
                        gamePanel.ui.showMessage("YOU NEED A KEY!");
                    }
                    break;
                case "Boots":
//                    gamePanel.playSE();
                    speed += 2;
                    gamePanel.object[i] = null;
                    gamePanel.ui.showMessage("SPEED INCREASED...");
                    break;
                case "Treasure":
                    gamePanel.ui.gameFinished = true;
                    gamePanel.stopMusic();
                    gamePanel.playSE(3);
                    break;
            }
        }
    }
}
