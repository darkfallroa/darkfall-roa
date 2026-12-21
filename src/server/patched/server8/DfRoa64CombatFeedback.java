import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class DfRoa64CombatFeedback {
    private DfRoa64CombatFeedback() { }

    static int damageKind(String name) {
        if(name==null)return 0;String n=name.toLowerCase(java.util.Locale.ROOT);
        if(n.contains("unholy")||n.contains("necrom"))return 8;
        if(n.contains("fire")||n.contains("burn"))return 2;
        if(n.contains("cold")||n.contains("frost")||n.contains("ice"))return 3;
        if(n.contains("lightning")||n.contains("electric"))return 4;
        if(n.contains("acid"))return 5;
        if(n.contains("holy"))return 6;
        if(n.contains("arcane"))return 7;
        if(n.contains("poison"))return 9;
        if(n.contains("bleed"))return 10;
        if(n.contains("impact"))return 11;
        if(n.contains("slash")||n.contains("pierc")||n.contains("bludgeon")||n.contains("physical"))return 1;
        return 0;
    }

    static SFVector3 metadata(float value,fsm hit) {
        int kind=0;
        if(hit!=null)try{kind=damageKind(hit.getEffectName());}catch(RuntimeException|AssertionError ignored){}
        return new SFVector3(value,0,kind);
    }

    static float amount(kpu event) {
        if(event==null||event.Position==null||!(event.kGu instanceof fsm))return 0;
        fsm hit=(fsm)event.kGu;
        if(Float.isNaN(hit.Magnitude)||Float.isInfinite(hit.Magnitude))return 0;
        if(hit.Type==2)return Math.abs(hit.Magnitude);
        if(hit.Type==1||hit.Type==4)return -Math.abs(hit.Magnitude);
        return 0;
    }

    public static void event(beo owner,kpu event,exv messages,SFGUID source) {
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        float value=amount(event);
        if(value==0||owner==null||owner.Kw()==null)return;
        jis session=owner.Kw();
        SFGUID destination=bvd.e(bvd.cZc,session.uD(),session.getGUID().getObjectSpaceGUID());
        ccc effect=(ccc)messages.a(13062,source,destination);
        spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig config=
                new spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig();

        config.SpecialEffectType=Math.abs("se_damage_number".hashCode());
        config.TargetPosition=new SFVector3(event.Position);
        fsm hit=(fsm)event.kGu;
        config.TargetObjectGUID=hit.TargetObjectGUID!=null?hit.TargetObjectGUID:messages.DT();

        config.SourcePosition=metadata(value,hit);
        config.Duration=1.0;config.ConfigType=10;
        config.StartTime=messages.yx().TotalTime;
        effect.dxf=config;effect.kl=messages.DT();

        messages.w(effect);
    }
}
