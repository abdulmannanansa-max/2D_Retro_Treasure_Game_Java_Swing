package Object;

import Main.GamePanel;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Door extends SuperObject{

    GamePanel gamePanel;

    public Door(GamePanel gamePanel) {

        name = "Door";
        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Resource/Objects/door.png"));
            utilityTools.scaleImage(image, gamePanel.tileSize, gamePanel.tileSize);

        } catch (IOException e) {
            e.printStackTrace();
        }

        collision = true;
    }
}
