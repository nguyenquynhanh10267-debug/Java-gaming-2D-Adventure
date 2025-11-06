package main;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;

import object.OBJ_Heart;
import object.OBJ_Key;
import object.SuperObject;

import java.awt.BasicStroke;
import java.awt.Color;


public class UI {
    GamePanel gp;
    Font prisaB;
    Graphics2D g2;
    BufferedImage heart_full, heart_half, heart_blank;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter =0;
    public boolean gameFinished = false;
    public String currentDialogue = " ";
    public int commandNum = 0;
    public int titleScreenState = 0;// 0: the first screen, 1: the second screen


    // double playTime;
    // DecimalFormat dFormat = new DecimalFormat("#0.00");// dinh dang so thap phan

    public UI(GamePanel gp){
        this.gp = gp;
        
        try{
            InputStream is = getClass().getResourceAsStream("/font/Purisa Bold.ttf");
            prisaB = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException e ){
            
            e.printStackTrace();
        } catch (IOException e){
            
            e.printStackTrace();
        }
        // CREATE HUB OBJECT
        SuperObject heart = new OBJ_Heart(gp);
        heart_full  = heart.image;
        heart_half = heart.image2;
        heart_blank = heart.image3;

    }

    public void showMessage(String text){
        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2){
        
        this.g2 = g2;
        g2.setFont(prisaB);
        // khu rang cua cua font chu
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Color.white);
        //TITLE STATE
        if(gp.gameState == gp.titleState){
            drawTitleScreen();
        }
        //PLAY STATE
        if(gp.gameState == gp.playState){
            drawPlayerLife();
            
        }
        //PAUSE STATE
        if(gp.gameState == gp.pauseState){
            drawPlayerLife();// co the an mang song nguoi choi khi tam dung = bo dong nay
            drawPauseScreen();
        }
        //DIALOGUE STATE
        if(gp.gameState == gp.dialogueState){
            drawPlayerLife();
            drawDialogueScreen();
        }
        
    }
    public void drawPlayerLife(){

  
        int x = gp.tileSize/2;
        int y = gp.tileSize/2;
        int i = 0;
        //DRAW MAX HEART
        while(i < gp.player.maxLife/2){
            g2.drawImage(heart_blank,x,y,null);
            i++;
            x+= gp.tileSize;
        }

        //RESET
        x = gp.tileSize/2;
        y = gp.tileSize/2;
        i = 0;

        // DRAW CURRENT LIFE
        while(i < gp.player.life){
            g2.drawImage(heart_half,x, y, null);
            i++;
            if(i < gp.player.life){ 
                g2.drawImage(heart_full,x,y,null);
            }
            i++;
            x += gp.tileSize;
        }
    }

    // ve man hinh title
    public void drawTitleScreen(){

        if(titleScreenState == 0){
            g2.setColor(new Color(0,0,0));
            g2.fillRect(0,0, gp.screenWidth, gp.screenHeight);
            //TITLE NAME
            g2.setFont(g2.getFont().deriveFont(Font.BOLD, 58F));// bold BOI DAM
            String text = "Blue Boy Adventure";
            int x = getXforCenteredText(text);
            int y = gp.tileSize*3;
            // SHADOW, do bong
            g2.setColor(Color.gray);
            g2.drawString(text, x+5, y+5);
            //MAIN COLOR
            g2.setColor(Color.white);
            g2.drawString(text,x,y);

            // BLUE BOY IMAGE
            x = gp.screenWidth/2 - (gp.tileSize*2)/2;
            y+=gp.tileSize*2;
            g2.drawImage(gp.player.down1, x,y, gp.tileSize*2,gp.tileSize*2,null);
            //MENU
            g2.setFont(g2.getFont().deriveFont(Font.BOLD, 32F));
            
            text = "NEW GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize*3.5;// chinh khoang cach chu "new game" so vs nhan vat
            g2.drawString(text, x, y);
            if(commandNum == 0){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "LOAD GAME";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 1){
                g2.drawString(">", x - gp.tileSize, y);
            }

            text = "QUIT";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);
            if(commandNum == 2){
                g2.drawString(">", x - gp.tileSize, y);
            }
        } 
        else if(titleScreenState == 1){

            //CLASS SELECTION SCREEN
            g2.setColor(Color.white);
            g2.setFont(g2.getFont().deriveFont(42F));
            String text = "Select your class!";
            int x = getXforCenteredText(text);
            int y = gp.tileSize*3;
            g2.drawString(text, x, y);

            text = "Fighter";
            x = getXforCenteredText(text);
            y += gp.tileSize*3;
            g2.drawString(text, x, y);

            if(commandNum ==0){
                g2.drawString(">", x-gp.tileSize, y);
            }

            text = "Thief";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);

            if(commandNum ==1){
                g2.drawString(">", x-gp.tileSize, y);
            }

            text = "Sorcerer";
            x = getXforCenteredText(text);
            y += gp.tileSize;
            g2.drawString(text, x, y);

            if(commandNum ==2){
                g2.drawString(">", x-gp.tileSize, y);
            }

            text = "Back";
            x = getXforCenteredText(text);
            y += gp.tileSize*2;
            g2.drawString(text, x, y);

            if(commandNum == 3){
                g2.drawString(">", x-gp.tileSize, y);
            }

        }

        
       
    }

    public void drawPauseScreen(){
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 80f));
        String text = "PAUSED";
        int x = getXforCenteredText(text);
       
        int y = gp.screenHeight/2;
        g2.drawString(text, x, y);
    }

    public void drawDialogueScreen(){
        //WINDOW    
        int x = gp.tileSize*2;
        int y = gp.tileSize/2;
        int width = gp.screenWidth - (gp.tileSize*4);
        int height = gp.tileSize*4;
        drawSubWindow(x, y, width, height);
        
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN,24F));
        x = x + gp.tileSize;
        y = y+ gp.tileSize;
        for(String line : currentDialogue.split("\n")){
            g2.drawString(line, x, y);
            y += 40;
        }
        
    
    }
    // draw cua so khung thoai
    public void drawSubWindow(int x, int y, int width, int height){
        // draw nen 
        Color c = new Color(0,0,0, 200);// 220 bieu thi do trong suot, moduc cua shape
        g2.setColor(c);// co the doi mau window moi
        g2.fillRoundRect(x, y, width, height, 35, 35);// ve hcn tron
        // ve khung trang
        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
    }
    // x can giua
    public int getXforCenteredText(String text){
        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - length/2;
        return x;
    }
}
