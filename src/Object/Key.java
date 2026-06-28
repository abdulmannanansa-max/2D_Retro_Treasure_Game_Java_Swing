package Object;

import Main.GamePanel;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Key extends SuperObject{

    GamePanel gamePanel;

    public Key(GamePanel gamePanel) {

        name = "Key";
        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Resource/Objects/key.png"));
            utilityTools.scaleImage(image,gamePanel.tileSize,gamePanel.tileSize);
        } catch (IOException e) {
            e.printStackTrace();
        }

        collision = true;
    }
}
