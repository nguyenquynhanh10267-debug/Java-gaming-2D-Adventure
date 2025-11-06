package main;

import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
public class KeyHandler implements KeyListener {
    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed;
    //debug
    boolean checkDrawTime = false;
    public KeyHandler(GamePanel gp){
        this.gp=gp;
    }
    @Override
    public void keyTyped(KeyEvent e) {
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode(); // return so phim duoc nhan
        //TITLE STATE
        if(gp.gameState == gp.titleState){

            if(gp.ui.titleScreenState == 0){
                if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP){
                    gp.ui.commandNum--;
                    if(gp.ui.commandNum < 0){
                        gp.ui.commandNum = 2;
                    }
                    
                }
                if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
                    gp.ui.commandNum++;
                    if(gp.ui.commandNum > 2){
                        gp.ui.commandNum = 0;
                    }
                }
                if(code == KeyEvent.VK_ENTER){
                    if(gp.ui.commandNum == 0){
                        gp.ui.titleScreenState = 1; // chuyen sang screem chon class nhan vat
                        //gp.gameState = gp.playState;
                        //gp.playMusic(0);
                    }
                    if(gp.ui.commandNum == 1){
                        // add later
                    }
                    if(gp.ui.commandNum == 2){
                        System.exit(0);// thoat khoi chuong trinh
                    }
                }
            }

            else if(gp.ui.titleScreenState == 1){
                if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP){
                    gp.ui.commandNum--;
                    if(gp.ui.commandNum < 0){
                        gp.ui.commandNum = 3;
                    }
                    
                }
                if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
                    gp.ui.commandNum++;
                    if(gp.ui.commandNum > 3){
                        gp.ui.commandNum = 0;
                    }
                }
                if(code == KeyEvent.VK_ENTER){
                    if(gp.ui.commandNum == 0){
                        System.out.println("Do some fighter specific stuff!");
                        gp.gameState = gp.playState;
                        gp.playMusic(0);
                    }
                    if(gp.ui.commandNum == 1){
                        System.out.println("Do some thief specific stuff!");
                        gp.gameState = gp.playState;
                        gp.playMusic(0);
                        
                    }
                    if(gp.ui.commandNum == 2){
                        System.out.println("Do some sorcerer specific stuff!");
                       gp.gameState = gp.playState;
                       gp.playMusic(0);
                    }
                    if(gp.ui.commandNum == 3){// tuy chon quay lai
                        gp.ui.titleScreenState = 0;
                        
                       
                    }
                }
            }

            
        }
        
        // PLAY STATE
        if(gp.gameState == gp.playState){
            if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP){
            upPressed = true;
            //System.out.println("Up");
            }
            if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
            downPressed = true;
           // System.out.println("Down");
            }
            if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT){
            leftPressed = true;
            //System.out.println("Left");
            }  
            if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT){
            rightPressed = true;
           // System.out.println("Right");
            }
            if(code == KeyEvent.VK_P){
                gp.gameState = gp.pauseState;
                // if(gp.gameState == gp.playState){
                //     gp.gameState = gp.pauseState;
                // } else if(gp.gameState == gp.pauseState){
                //     gp.gameState=gp.playState;
                // }
            }
            // hop thoai hien thi khi an phim enter
            if(code == KeyEvent.VK_ENTER){
                //gp.gameState = gp.pauseState;
                enterPressed = true;
            }
            //DEBUG
            if(code == KeyEvent.VK_T){
                if(checkDrawTime == false){
                checkDrawTime = true;
            }
                else if(checkDrawTime == true){
                checkDrawTime = false;
                }
            }
        }
        // PAUSE STATE
        else if(gp.gameState == gp.pauseState){
            if(code == KeyEvent.VK_P){
                gp.gameState = gp.playState;
                
            }
        }
        // DIALOGUE STATE
        else if(gp.gameState == gp.dialogueState){
            if(code == KeyEvent.VK_ENTER){
                gp.gameState = gp.playState;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode(); // return so phim duoc nhan
        
        if(code == KeyEvent.VK_W|| code == KeyEvent.VK_UP){
            upPressed = false;
            //System.out.println("Up");
        }
        if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN){
            downPressed = false;
           // System.out.println("Down");
        }
        if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT){
            leftPressed = false;
            //System.out.println("Left");
        }
        if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT){
            rightPressed = false;
           // System.out.println("Right");
        }
    }
    
}
