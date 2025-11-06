
package main;
import object.OBJ_Boots;
import object.OBJ_Chest;
import object.OBJ_Door;
import object.OBJ_Key;
import enity.NPC_OldMan;
// class để đặt vật phẩm vào trong game
public class AssetSetter {
    GamePanel gp;
    public AssetSetter(GamePanel gp){
        this.gp = gp;
    }
    public void setObject(){
        gp.obj[0] = new OBJ_Key(gp);
        gp.obj[0].worldX = gp.tileSize * 19;
        gp.obj[0].worldY = gp.tileSize * 8; 

        gp.obj[1] = new OBJ_Key(gp);
        gp.obj[1].worldX = gp.tileSize * 8;
        gp.obj[1].worldY = gp.tileSize * 20;

        gp.obj[2] = new OBJ_Key(gp);
        gp.obj[2].worldX = gp.tileSize * 38;
        gp.obj[2].worldY = gp.tileSize * 30;

        gp.obj[3] = new OBJ_Door(gp);
        gp.obj[3].worldX = gp.tileSize * 34;
        gp.obj[3].worldY = gp.tileSize * 8;

        gp.obj[4] = new OBJ_Door(gp);
        gp.obj[4].worldX = gp.tileSize * 23;
        gp.obj[4].worldY = gp.tileSize * 28;

        gp.obj[5] = new OBJ_Door(gp);
        gp.obj[5].worldX = gp.tileSize * 18;
        gp.obj[5].worldY = gp.tileSize * 20;

        gp.obj[6] = new OBJ_Chest(gp);
        gp.obj[6].worldX = gp.tileSize * 30;
        gp.obj[6].worldY = gp.tileSize * 11;

        gp.obj[7] = new OBJ_Boots(gp);
        gp.obj[7].worldX = gp.tileSize * 17;
        gp.obj[7].worldY = gp.tileSize * 11;
    }
    public void setNPC(){
        gp.npc[0] = new NPC_OldMan(gp);
        gp.npc[0].worldX = gp.tileSize*21;
        gp.npc[0].worldY = gp.tileSize*21;
    }
}
