package Object;

import Main.GamePanel;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Treasure extends SuperObject{
GamePanel gamePanel;

    public Treasure(GamePanel gamePanel) {
        name = "Treasure";
        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Resource/Objects/chest.png"));
            utilityTools.scaleImage(image, gamePanel.tileSize, gamePanel.tileSize);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
