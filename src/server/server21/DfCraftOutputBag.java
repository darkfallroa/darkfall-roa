import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFGUID;


public final class DfCraftOutputBag {
    private static int traces;
    private static boolean enabled(){return "roa64".equals(System.getProperty("dfhost.clientProfile"));}
    static boolean usable(aji node){
        if(node==null||!(node.xA() instanceof buk))return false;
        buk bag=(buk)node.xA();return bag.zv()&&!bag.Xa()&&!bag.Xb();
    }
    static SFGUID selected(aji selector){
        if(selector==null||!(selector.xA() instanceof lbi)||!selector.xB())return null;
        SFGUID result=null;
        for(Object raw:selector.xz()){
            aji node=(aji)raw;
            if(!usable(node)||node.xy()!=selector||result!=null)return null;
            result=node.xA().getGUID();
        }
        return result;
    }
    public static SFGUID select(beo player){
        if(!enabled()||player==null||player.eR()==null||!(player.eR().rK() instanceof jua))return null;
        cbg raw=player.Kv().c(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if(!(raw instanceof ici)||((cgf)raw).adp()<=0)return null;
        jua inventory=(jua)player.eR().rK();
        SFGUID chosen=selected(inventory.ccW().fp(raw.getGUID()));
        if(chosen!=null&&traces++<16)dkh.c(3,"CraftOutputBag","Craft output selected bag "+chosen);
        return chosen;
    }
    static SFGUID resolve(SFGUID fallback,SFGUID chosen,aji node){
        return chosen!=null&&usable(node)&&chosen.equals(node.xA().getGUID())?node.xA().getGUID():fallback;
    }
    public static SFGUID destination(SFGUID fallback,beo player,SFGUID chosen){
        if(!enabled()||chosen==null||player==null||player.eR()==null||!(player.eR().rK() instanceof jua))return fallback;
        jua inventory=(jua)player.eR().rK();


        return resolve(fallback,chosen,inventory.ccW().fp(chosen));
    }
    private DfCraftOutputBag(){}
}
