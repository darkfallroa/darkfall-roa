import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import dfhost.loot.*;


public final class DfTalismanCombat {
    private static TalismanCombatRules rules;
    private static final TalismanCombatRules.Suppression pvp=new TalismanCombatRules.Suppression();
    private static boolean failed;
    private static boolean enabled(){return "roa64".equals(System.getProperty("dfhost.clientProfile"));}
    static TalismanCombatRules rules() {
        if(rules==null)try{rules=new TalismanCombatRules(new ByteArrayInputStream(TalismanCombatData.XML.getBytes(StandardCharsets.UTF_8)));}
        catch(Exception error){throw new IllegalStateException("Invalid recovered talisman combat rules",error);}return rules;
    }
    static int character(beo player){return player.getGUID()==null?0:player.getGUID().getObjectSpaceGUID();}
    static boolean suppressed(beo player){int id=character(player);return id<=0||pvp.active(id,System.currentTimeMillis());}
    static void touch(beo player) {
        int id=character(player);if(id<=0)return;
        if(pvp.touch(id,System.currentTimeMillis(),rules().pvpMillis)) {
            dfhost.HostBridge.hostLog("talisman: PvP bonuses suppressed character="+id+" seconds="+rules().pvpMillis/1000);
            if(player.Kw()!=null)DfFigurinePlacement.say(player,"PvP combat: talisman bonuses are suppressed for "+rules().pvpMillis/1000+" seconds.");
        }
    }
    static gcu source(epa function,gsx event) {
        kof object=event==null||event.IW==null||function.MessageDelegator==null?null:function.MessageDelegator.br(event.IW);
        return object instanceof gcu?(gcu)object:null;
    }
    static boolean monster(gcu object){return object instanceof cgv&&!(object instanceof beo);}
    static boolean harmful(int effect){return effect>0&&hsj.bvG().isDescendant(effect,mk.ud);}
    static List<buk> equipped(beo player) {
        if(player.eR()==null||!(player.eR().rK() instanceof jua))return Collections.emptyList();
        return equipped(((jua)player.eR().rK()).bUF());
    }
    static List<buk> equipped(Map layers) {
        List<buk> result=new ArrayList<buk>();


        SFPaperdollConstants$LayerTypes talismanLayer=SFPaperdollConstants$LayerTypes.valueOf("LAYER_RUNE_BOOK");
        gan layer=(gan)layers.get(talismanLayer);
        kgb slot=layer==null?null:layer.uZ(0);buk item=slot==null?null:slot.kqF;
        if(item!=null&&item.br()>=905570&&item.br()<=905574&&item.eo()==1
                &&item.zr()==talismanLayer&&item.Xa()&&item.WS()==0)result.add(item);
        return result;
    }
    static float stat(beo player,int index) {
        if(suppressed(player))return 0;
        return stat(equipped(player),index);
    }
    static float stat(List<buk> worn,int index) {
        float[] values=new float[worn.size()];
        for(int i=0;i<values.length;i++){dsy value=worn.get(i).js(TalismanRolls.TYPES[index]);if(value instanceof efr)values[i]=((efr)value).OX();}
        return rules().stack(index,values);
    }
    static float typed(beo player,int effect,int first) {
        float result=0;Set<Integer> seen=new HashSet<Integer>();dux tree=hsj.bvG();
        for(int id=effect,depth=0;id>0&&depth<128;depth++) {
            fcv node=tree.pi(id);if(!(node instanceof bei))break;
            int index=TalismanCombatRules.protectionIndex(((bei)node).Ko());
            if(index>=0&&seen.add(index))result+=stat(player,first+index);
            int parent=tree.ph(id);if(parent==id)break;id=parent;
        }
        return result;
    }
    public static float magnitude(float original,epa function,gcu target,gsx event) {
        if(!enabled()||event==null||target==null)return original;
        try {
            gcu source=source(function,event);boolean harmful=harmful(event.EffectType);
            if(source instanceof beo&&target instanceof beo&&source!=target&&harmful){touch((beo)source);touch((beo)target);}
            if(!(source instanceof beo))return original;
            beo player=(beo)source;boolean suppressed=suppressed(player);
            boolean healing=event.EffectType==hsj.bvG().getType("Health Bonus");
            return TalismanCombatRules.magnitude(original,true,monster(target),harmful,suppressed,healing,
                monster(target)&&harmful&&!suppressed?typed(player,event.EffectType,45):0,
                healing&&!suppressed?stat(player,59):0);
        }catch(RuntimeException error){failure(error);return original;}
    }
    public static float protection(float original,epa function,gcu target,gsx event) {
        if(!enabled()||!(target instanceof beo)||event==null)return original;
        try {
            gcu source=source(function,event);beo player=(beo)target;
            if(!monster(source)||!harmful(event.EffectType))return original;
            return TalismanCombatRules.protection(original,true,true,suppressed(player),typed(player,event.EffectType,31));
        }catch(RuntimeException error){failure(error);return original;}
    }
    private static void failure(Exception error){if(!failed){failed=true;dfhost.HostBridge.hostLog("talisman: combat bonus refused; base combat unchanged: "+error);}}
    private DfTalismanCombat(){}
}
