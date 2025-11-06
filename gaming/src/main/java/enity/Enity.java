package enity;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Enity {

    GamePanel gp;
    public int worldX, worldY;
    public int speed;
    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public String direction;

    public int spriteCounter = 0;
    public int spriteNum = 1;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);// vung ran mac dinh cho tat ca object
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;
    public int actionLockCounter = 0;
    String dialogues[] = new String[20];// hien chi text cho hop vb
    int dialogueIndex = 0;

    // CHARACTER STATUS
    public int maxLife;
    public int life;


    public Enity (GamePanel gp){
        this.gp=gp;
    }
    public void setAction(){

    }
    public void speak(){
         if(dialogues[dialogueIndex]==null){
            dialogueIndex = 0;
        }
        gp.ui.currentDialogue = dialogues[dialogueIndex];
        dialogueIndex++;
        // npc doi dien vs player khi noi chuyen
        switch(gp.player.direction){
            case "up":
                direction = "down";
                break;
            case "down":
                direction = "up";
                break;
            case "left":
                direction = "right";
                break;
            case "right":
                direction = "left";
                break;
        }
    }
    public void update(){
        setAction();
        collisionOn = false;
        //kiem tra va cham giua player with npc
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, false);
        gp.cChecker.checkPlayer(this);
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
            spriteCounter =0;// reset lai bo dem
        }
    }
    public void draw(Graphics2D g2){
        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX; // giu cho player luon o trung tam
        int screenY = worldY - gp.player.worldY + gp.player.screenY;
            // tao ranh gioi hien thi giup tiet kiem bo nho neu map too big
        if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
               worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
               worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
               worldY - gp.tileSize < gp.player.worldY + gp.player.screenY)
        {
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
                    // ve tile tai vi tri (x,y)
            g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
            
        }
        // chỗ này để tối ưu hóa việc vẽ chỉ khi vật phẩm nằm trong
    }
    
    public BufferedImage setup(String imagePath){
        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;
        try{
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);
        } catch(IOException e){
            e.printStackTrace();
        }
        return image;
    }
}
