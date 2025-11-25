package Main;

import Entity.Player;
import Tile.TileManager;
import Object.SuperObject;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{

//    variables
    final int originalTileSize = 16;
    final int scale = 3;

    public int tileSize = originalTileSize * scale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public int screenWidth = tileSize * maxScreenCol;
    public int screenWeight = tileSize * maxScreenRow;

    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    /*public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;
*/    int FPS = 60;


//    Instances
    public CollisionChecker collisionChecker = new CollisionChecker(this);
    TileManager tileManager = new TileManager(this);
    KeyHandler keyHandler = new KeyHandler();

    public ObjectSetter objectSetter = new ObjectSetter(this);

    public UI ui = new UI(this);

    Sound sound = new Sound();
    Sound soundEffect = new Sound();

    public Player player = new Player(this, keyHandler);
    public SuperObject object[] = new SuperObject[10];

    public Thread gameThread;
    /*//Players default position
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4;*/

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenWeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyHandler);
        this.setFocusable(true);
    }

    public void setUpGame(){
        objectSetter.setObject();

        playMusic(0);
        /*playMusic(0);
        playMusic(0);*/
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000/FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while(gameThread != null){

//            long currentTime = System.nanoTime();
//            System.out.println("Current Time: "+currentTime);
            update();

            repaint();
            /*System.out.println("This game loop is running");*/


            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime /= 1000000;

                if (remainingTime < 0) {
                    remainingTime = 0;
                }
                Thread.sleep((long) remainingTime);
                nextDrawTime += drawInterval;

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void update() {

        player.update();

    }
    public void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        long drawStart = 0;
        if(keyHandler.checkDrawTime == true)
        drawStart = System.nanoTime();

//  Tile
        tileManager.draw(g2);

//  Object
        for (int i = 0; i < object.length; i++) {
            if (object[i] != null) {
                object[i].draw(g2,this);
            }
        }
//  Player
        player.draw(g2);

//  UI
        ui.draw(g2);

        if (keyHandler.checkDrawTime == true){

            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;

            g2.setColor(Color.WHITE);
            g2.drawString("Draw Time"+passed, 10, 400);
            System.out.println("Draw Time"+passed);
            g2.dispose();
        }
    }

    public void playMusic(int i){

        sound.setFile(i);
        sound.play();
        sound.loop();
    }

    public void stopMusic(){

        sound.stop();
    }

    public void playSE(int i){

        soundEffect.setFile(i);
        soundEffect.play();
    }
}
