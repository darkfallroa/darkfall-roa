// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFSkillTagInfo;

public final class qlo {
    public final Set cfqk;
    public final Set cfql;
    public final Set cfqm;
    public final Set cfqn;
    public final Set cfqo;
    public final Set cfqp;
    public final Set cfqq;
    public final boolean cfqr;
    public final boolean cfqs;
    private static Map alkl;

    public qlo(Set set2, Set set3, Set set4, Set set5, Set set6, Set set7, Set set8, boolean bl) {
        this.cfqk = set2;
        this.cfql = set3;
        this.cfqm = set4;
        this.cfqn = set5;
        this.cfqo = set6;
        this.cfqp = set7;
        this.cfqq = set8;
        this.cfqr = !set8.isEmpty();
        this.cfqs = bl;
    }

    public static Map vbh() {
        if (alkl == null) {
            alkl = qlo.vbj();
        }
        return alkl;
    }

    public static void vbi() {
        try {
            new qor().ved();
        }
        catch (Exception exception) {
            nhv.aav(5, "SFSkillTagData", "reload() failed: " + String.valueOf(exception));
        }
        alkl = qlo.vbj();
    }

    private static Map vbj() {
        HashMap<Integer, qlo> hashMap = new HashMap<Integer, qlo>();
        for (SFSkillTagInfo sFSkillTagInfo : dho.poy().values()) {
            hashMap.put(sFSkillTagInfo.SkillType, new qlo(sFSkillTagInfo.Category, sFSkillTagInfo.School, sFSkillTagInfo.WeaponType, sFSkillTagInfo.Effect, sFSkillTagInfo.DamageType, sFSkillTagInfo.Target, sFSkillTagInfo.CooldownGroup, sFSkillTagInfo.atox));
        }
        return hashMap;
    }
}

