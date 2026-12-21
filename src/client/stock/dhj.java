// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dhj {
    private Map wrp = ner.rzk();
    private lyt wrq = null;
    private boolean wrr = true;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dhj(boolean bl) {
        this.wrr = bl;
        if (this.wrr) {
            lyr lyr2 = new lyr();
            lyr2.aaa(this);
            this.wrq = lyr2;
        } else {
            this.wrq = new lyd();
        }
    }

    public lyt iqc() {
        return this.wrq;
    }

    public dhf aqx(String string) {
        return this.aaj(string, false);
    }

    public dhf aaj(String string, boolean bl) {
        if (string == null) {
            return null;
        }
        return this.aat(kps.arm(string), bl);
    }

    public dhf bxw(int n) {
        return this.aat(n, false);
    }

    public dhf aat(int n, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillFactory", "createSkill() SkillType is invalid.");
            return null;
        }
        String string = kps.dww(n);
        if (string == null) {
            nhv.aav(5, "SFSkillFactory", "createSkill() SkillType " + n + " is invalid, getName() could not get skill name.");
            return null;
        }
        dhf dhf2 = (dhf)this.wrp.get(n);
        if (dhf2 == null) {
            String string2 = this.aqy(string);
            dhf2 = this.aak(string2, bl);
            if (dhf2 == null) {
                nhv.aav(5, "SFSkillFactory", "createSkill() Skill '" + string + "' could not be loaded, loadSkill() returned null.");
                return null;
            }
            this.wrp.put(n, dhf2);
        }
        return dhf2.ion();
    }

    private dhf aak(String string, boolean bl) {
        assert (string != null);
        try {
            return this.wrq.aav(string.toLowerCase(), bl);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private String aqy(String string) {
        if (this.wrr) {
            return SFDarkfallConfig.bpuv + string + ".xml";
        }
        return SFDarkfallConfig.bptx + string + ".xml";
    }
}

