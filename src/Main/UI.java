package Main;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

import Object.Key;

public class UI {

    GamePanel gamePanel;
    Font arial_40, arial_80B;

    BufferedImage keyImage;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    private double playTime;
    DecimalFormat decimalFormat = new DecimalFormat("0.00");

    public UI(GamePanel gamePanel){
        this.gamePanel = gamePanel;
        arial_40  = new Font("Arial",Font.PLAIN,40);
        arial_80B  = new Font("Arial",Font.BOLD,70);
        Key key = new Key(gamePanel);
        keyImage = key.image;

    }

    public void showMessage(String text) {

        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2){

        if (gameFinished == true) {
            g2.setFont(arial_40);
            g2.setColor(Color.WHITE);
            String text ;
            int textLength, x, y;

            text = "YOU FOUND THE TREASURE";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth(); // Length of the text
             x = gamePanel.screenWidth/2 - textLength/2;
             y = gamePanel.screenWeight/2 - (gamePanel.tileSize*3);
            g2.drawString(text,x,y);


//            FOR DEBUGGING
            text = "YOUR TIME: "+decimalFormat.format(playTime)+" !";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth(); // Length of the text
            x = gamePanel.screenWidth/2 - textLength/2;
            y = gamePanel.screenWeight/2 + (gamePanel.tileSize*4);
            g2.drawString(text,x,y);


            g2.setFont(arial_80B);
            g2.setColor(Color.YELLOW);
            text = "CONGRATULATIONS";
            textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            x = gamePanel.screenWidth/2 - textLength/2;
            y = gamePanel.screenWeight/2 + (gamePanel.tileSize*2);
            g2.drawString(text,x,y);

            gamePanel.gameThread = null;
        }
        else {
                g2.setFont(arial_40);
                g2.setColor(Color.WHITE);
                g2.drawImage(keyImage,gamePanel.tileSize/2, gamePanel.tileSize/2, gamePanel.tileSize, gamePanel.tileSize, null);
                g2.drawString("x "+gamePanel.player.hasKey, 74, 65);

//        Time
            playTime += (double)1/60;
            g2.drawString("Time: "+decimalFormat.format(playTime),gamePanel.tileSize*11,65);

//        Message
        if (messageOn == true){

            g2.setFont(g2.getFont().deriveFont(20f));
            g2.drawString(message, gamePanel.tileSize/2,gamePanel.tileSize*2);
            messageCounter++;

            if (messageCounter > 120) {
                messageCounter = 0;
                messageOn = false;
            }
            }
        }
    }
}
