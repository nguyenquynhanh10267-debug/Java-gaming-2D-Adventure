package main;

import java.awt.Dimension;
import java.awt.Color;
import javax.swing.JPanel;
import java.awt.Graphics2D;
import object.SuperObject;
import enity.Enity;
import enity.Player;

import tile.TileManager;

import java.awt.Graphics;
public class GamePanel extends JPanel implements Runnable {
    final int originalTileSize = 16;//16*16 tile
    final int scale = 3;

    public final int tileSize = originalTileSize * scale;//48*48 tile
        // hang
    public final int maxScreenCol = 16;
        // cot
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;//768 pixel
    public final int screenHeight = tileSize * maxScreenRow;//576 pixel

    // World settings
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    
    // FPS
    int FPS = 60;

    //System
    TileManager tileM = new TileManager(this);
    // Thread: bắt đầu và dừng khi 1 luồng bắt đầu
    // giữ cho chương trình chạy đến khi dừng 

    public KeyHandler keyH = new KeyHandler(this);
    Sound music = new Sound();
    Sound se = new Sound(); 
    public CollisionChecker cChecker = new CollisionChecker(this);// kiem tra va cham
    public AssetSetter aSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    public UtilityTool uTool = new UtilityTool();
    public EventHandler eHandler = new EventHandler(this);
    Thread gameThread;
    //ENITY AND OBJECT
    public Player player = new Player(this, keyH);
    public SuperObject obj[] = new SuperObject[10];// 10 objects
    public Enity npc[] = new Enity[10];
    //GAME STATE 
    // trang thai tro choi  
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
    // // set player's default position
    // int playerX = 100;
    // int playerY = 100;
    // // toc do di chuyen cua player la 4 pixels
    // int playerSpeed = 4;

    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        // thêm keylistener vào gamepanel
        this.addKeyListener(keyH);
        // cho phép JPanel nhận sự kiện từ bàn phím
        this.setFocusable(true);
    }
    // thiết lập vật phẩm trong game
    public void setupGame(){
        aSetter.setObject();
        aSetter.setNPC();
        //playMusic(0); //phat nhac
        //stopMusic();
        gameState = titleState;
    }

    // khoi tao luong
    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    // method delta
    public void run(){
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while(gameThread != null){
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >=1){
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if(timer >= 1000000000){
                //System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update(){
        if(gameState == playState){
            //PLAYER
            player.update();
            //NPC
            for(int i=0;i<npc.length;i++){
                if(npc[i] != null){
                    npc[i].update();
                }
            }
        }
        if(gameState == pauseState){
            //nothing
        }
       //player.update();
    }
    // method draw everything tren java
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        // Debug
        long drawStart = 0;
        if(keyH.checkDrawTime == true){
            drawStart = System.nanoTime();// lay thoi gian hien tai
        }
        //TITLE SCEEN
        if(gameState == titleState){
            ui.draw(g2);
        }
        // OTHERS
        else{
            //draw here
            //tile
            tileM.draw(g2);

            //object
            for(int i =0; i < obj.length; i++){
                if(obj[i] != null){// tranh null pointer exception
                    obj[i].draw(g2, this);
                }
            }
            //NPC
            for(int i=0; i < npc.length;i++){
                if(npc[i] != null){
                    //int npcY = npc[i].worldY;
                    // if(playerY < npcY){
                    //     player.draw(g2);
                    //      npc[i].draw(g2);
                    // } else {
                        npc[i].draw(g2);
                        //player.draw(g2);
                    //}
                   
                }
            }
            //PLAYER
            player.draw(g2);

           
            //UI
            ui.draw(g2);

        }
        

        //Debug
        if(keyH.checkDrawTime == true){
            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;
            g2.setColor(Color.white);
            g2.drawString("Draw time: " + passed, 10, 400);
            System.out.println("Draw time: " + passed);


        }
        
        g2.dispose();// ban  hoaan tat
    }
    public void playMusic(int i){
        music.setFile(i);
        music.play();
        music.loop();
    }
    public void stopMusic(){
        music.stop();
    }
    public void playSE(int i){// sound effect
        se.setFile(i);
        se.play();
    }



}
