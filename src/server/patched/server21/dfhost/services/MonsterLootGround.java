package dfhost.services;
import spenefett.util.SFVector3;


public final class MonsterLootGround {
    public static SFVector3 atHeight(SFVector3 source,float height){
        if(source==null)return null;
        SFVector3 result=new SFVector3(source);
        if(Float.isFinite(height)&&height<=source.y+2&&height>=source.y-2046)result.y=height+.1f;
        return result;
    }
    public static SFVector3 below(SFVector3 source){
        if(source==null||!Float.isFinite(source.x)||!Float.isFinite(source.y)||!Float.isFinite(source.z))return source;
        float height=Ground.heightAt(source.x,source.z,source.y+2,2048);
        if(!Float.isFinite(height))NativeServices.log("loot: aerial corpse ground unavailable at "+source+"; original position retained");
        return atHeight(source,height);
    }
    private MonsterLootGround(){}
}
