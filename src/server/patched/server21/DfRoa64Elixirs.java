import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;


public final class DfRoa64Elixirs {
    static boolean enabled(){return "roa64".equals(System.getProperty("dfhost.clientProfile"));}
    static boolean stat(int type){return type>=160&&type<=240&&(type-160)%16==0;}
    static float gain(float base,float cap,float amount,boolean nectar){
        if(!Float.isFinite(base)||!Float.isFinite(cap)||!Float.isFinite(amount)||base<0||cap<=0||amount<=0)
            throw new IllegalArgumentException("Invalid permanent-stat input");
        if(base>=cap){if(nectar)return 0;throw new IllegalArgumentException("Attribute already at consumable cap");}
        if(cap>=120&&base<110)throw new IllegalArgumentException("Elixirs require a base attribute of at least 110");

        return amount;
    }
    @SuppressWarnings("unchecked")
    public static void registerTypes(Map numbers,Map names){
        if(!enabled())return;
        String key="MaxAttributeBoost".toLowerCase(Locale.ROOT);
        Object existing=numbers.get(2748),named=names.get(key);
        if(existing!=null&&(!(existing instanceof emx)||((emx)existing).eDf!=2||!((emx)existing).Name.equals("MaxAttributeBoost")))
            throw new IllegalStateException("Elixir attribute ID collision");
        if(named!=null&&(!(named instanceof emx)||((emx)named).Type!=2748))
            throw new IllegalStateException("Elixir attribute name collision");
        if(existing==null){emx info=new emx(2748,"MaxAttributeBoost",2,false,false);numbers.put(2748,info);names.put(key,info);}
    }
    static dsr modifier(ixt function,efr attribute,jya request,int effect,float amount){
        dsr result=new dsr();result.setGUID(function.MessageDelegator.DT());result.bm(-3.0);
        result.Cb(2);result.kF(0);result.jU(request.IW);result.Cd(request.NG);result.Ce(request.IY);
        result.ab(effect);result.lR(request.hQ);result.g(function.GUID);result.fU(attribute.getType());
        result.Cc(0);result.fe(0);result.fd(amount);result.ff(amount);return result;
    }
    public static boolean handle(ixt function,int operation,ayz message){
        if(!enabled()||!(message instanceof jya))return false;
        jya request=(jya)message;
        kof target=message.TargetObjectGUID==null?null:function.MessageDelegator.br(message.TargetObjectGUID);
        if(!(target instanceof gcu)||!hsj.bvJ().isDescendant(((gcu)target).br(),lft.lam))return false;
        gcu item=(gcu)target;
        boolean success=false;
        try{
            if(request.hQ<=0||request.jUl==null||!lft.Kr(item.br()))throw new IllegalArgumentException("Missing locked consumable context");
            boolean nectar="r_Nectar of the Gods".equals(item.getResourceName());
            dsy rawCap=item.aup().js(2748);
            float cap=rawCap instanceof efr?((efr)rawCap).OX():nectar?75:100;
            List<dsr> prepared=new ArrayList<dsr>();
            for(Object raw:item.aup().getAttributeMap().values()){
                dsy attribute=(dsy)raw;if(!(attribute instanceof efr)||!stat(attribute.getType()))continue;
                efr base=null;
                for(efr candidate:request.jUl)if(candidate!=null&&candidate.getType()==attribute.getType()){
                    if(base!=null)throw new IllegalArgumentException("Duplicate base attribute");base=candidate;
                }
                if(base==null)throw new IllegalArgumentException("Missing base attribute");
                float amount=gain(base.aBS(),cap,((efr)attribute).OX(),nectar);
                if(amount==0)continue;
                int effect=hsj.bvG().getType(attribute.getName()+" Bonus");
                if(effect<=0)throw new IllegalArgumentException("Missing stat effect");
                prepared.add(modifier(function,(efr)attribute,request,effect,amount));
            }
            if(prepared.isEmpty())throw new IllegalArgumentException("No eligible attribute to improve");


            for(dsr bonus:prepared)function.a(message.SourceObjectGUID,bonus);
            success=true;
        }catch(IllegalArgumentException refused){
            dfhost.HostBridge.hostLog("elixir: refused "+item.getResourceName()+": "+refused.getMessage());
        }
        if(message.Cq())function.a(message,success);function.aAC();return true;
    }
    private DfRoa64Elixirs(){}
}
