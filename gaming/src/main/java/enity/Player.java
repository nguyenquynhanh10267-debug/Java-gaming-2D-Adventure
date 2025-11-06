package enity;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import main.KeyHandler;
//import java.awt.Color;
import main.UtilityTool;
import main.GamePanel;

public class Player extends Enity{
    //GamePanel gp;
    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    //public int hasKey = 0; // so chia khoa nguoi choi co duoc


    public Player(GamePanel gp, KeyHandler keyH){
        super(gp);// ke thua tu lop enity
        //this.gp = gp;
        this.keyH = keyH;
        screenX = gp.screenWidth /2 - (gp.tileSize /2);
        screenY = gp.screenHeight /2 - (gp.tileSize/2); // vi tri player luon o giua man hinh
        
        solidArea = new Rectangle(8, 16, 32, 32);
        solidAreaDefaultX = solidArea.x;// luu vi tri ban dau de reset khi can
        solidAreaDefaultY = solidArea.y;
        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues(){
        // vi tri khoi dau cua player trong the gioi
        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "down";

        //PLAYER STATUS
        maxLife = 6; // 2 life = 1 heart
        life = maxLife;
    }
    public void getPlayerImage(){
        
        up1 = setup("/player/boy_up_1");
        up2 = setup("/player/boy_up_2");
        down1 = setup("/player/boy_down_1");
        down2 = setup("/player/boy_down_2");
        left1 = setup("/player/boy_left_1");
        left2 = setup("/player/boy_left_2");
        right1 = setup("/player/boy_right_1");
        right2 = setup("/player/boy_right_2");
    }
    

    public void update(){ // call 60 times per second
         if(keyH.upPressed == true || keyH.downPressed == true ||
                     keyH.leftPressed == true || keyH.rightPressed == true){
            // neu co 1 phim duoc nhan thi moi di chuyen
            // thay doi vi tri player theo key pressed
            if(keyH.upPressed == true){
            // nguoi choi di chuyen len tren
                direction = "up";
                //worldY -= speed;
            
            } else if(keyH.downPressed == true){
                // nguoi choi di chuyen xuong duoi
                direction = "down";
                //worldY += speed;
            
            } else if(keyH.leftPressed == true){
                // nguoi choi di chuyen sang trai
                direction = "left";
                //worldX -= speed;
            
            } else if(keyH.rightPressed == true){
                // nguoi choi di chuyen sang phai
                direction = "right";
                //worldX += speed;
            
            }
            // check tile collision
            collisionOn = false;
            gp.cChecker.checkTile(this);

            // check object collision
            int objIndex = gp.cChecker.checkObject(this, true);
            pickUpObject(objIndex);

            //CHECK NPC CONLLISION
            int npcIndex = gp.cChecker.checkEnity(this, gp.npc);
            interactNPC(npcIndex);

            //CHECK EVENT
            gp.eHandler.checkEvent();
            gp.keyH.enterPressed = false;

            // if collision is false, player can move
            if(collisionOn == false){
                switch(direction){
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }
            }
            // them bo dem de thay doi sprite
            spriteCounter++;
            if(spriteCounter > 12){
                if(spriteNum ==1){
                    spriteNum =2;
                } else if (spriteNum ==2){
                    spriteNum =1;
                }
            spriteCounter = 0;// reset lai bo dem
            }
            System.out.println("location x: " + worldX/gp.tileSize + " location y: " + worldY/gp.tileSize);
        }
        
    }
    public void pickUpObject(int index){
        // xu ly khi nguoi choi nhan duoc object
        if(index != 999){
        }
    
    }
    public void interactNPC(int i){
        if(i != 999){ // hien thi message khi enter
            // if(gp.keyH.enterPressed == true){
            //     gp.gameState = gp.dialogueState;
            //     gp.npc[i].speak();
            // }
            gp.gameState = gp.dialogueState;
            gp.npc[i].speak();
        }
         //gp.keyH.enterPressed = false;
    }

    public void draw(Graphics2D g2){

        // g2.setColor(Color.white);
        // g2.fillRect(x, y, gp.tileSize, gp.tileSize);
        
        BufferedImage image = null;
        switch(direction){
            case "up":
                if(spriteNum ==1){
                    image = up1;
                }
                if(spriteNum ==2){
                    image = up2;
                }
        
                break;
            case "down":
                if(spriteNum ==1){
                    image = down1;
                }
                if(spriteNum ==2){
                    image = down2;
                }
                
                break;
            case "left":
                if(spriteNum ==1){
                    image = left1;
                }
                if(spriteNum ==2){
                    image = left2;
                }
                
                break;
            case "right":
                if(spriteNum ==1){
                    image = right1;
                }
                if(spriteNum ==2){
                    image = right2;
                }
                
                break;
        }
        g2.drawImage(image, screenX,screenY, null);
    }

}
