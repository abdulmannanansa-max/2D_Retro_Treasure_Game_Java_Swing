package Object;

import Main.GamePanel;

import javax.imageio.ImageIO;
import java.io.IOException;

public class Boots extends SuperObject{
    GamePanel gamePanel;
    public Boots(GamePanel gamePanel) {

        name = "Boots";
        try{
            image = ImageIO.read(getClass().getResourceAsStream("/Resource/Objects/boots.png"));
            utilityTools.scaleImage(image,gamePanel.tileSize,gamePanel.tileSize);

        } catch (IOException e) {
            e.printStackTrace();
        }

        collision = true;
    }
}
