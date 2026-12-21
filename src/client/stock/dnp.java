// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$VisibilityTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

public class dnp {
    public static final int xsk = 1;
    public static final int xsl = 2;
    public static final int xsm = 4;
    public static final int xsn = 8;
    public static final int xso = 16;
    public static final int xsp = 32;
    public static final int xsq = 64;
    public static final int xsr = 128;
    public static final int xss = 256;
    private SFSkillConstants$SkillPartTypes xns = null;
    private SFSkillConstants$TargetObjectTypes xnt = null;
    private int SpecialEffectType = 0;
    private double xst = 0.0;
    private int ConfigType = 0;

    public SFSkillConstants$SkillPartTypes iyq() {
        return this.xns;
    }

    public void aal(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.xns = sFSkillConstants$SkillPartTypes;
    }

    public SFSkillConstants$TargetObjectTypes iyr() {
        return this.xnt;
    }

    public void aac(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        this.xnt = sFSkillConstants$TargetObjectTypes;
    }

    public int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public void setSpecialEffectType(int n) {
        this.SpecialEffectType = n;
    }

    public double jar() {
        return this.xst;
    }

    public void afi(double d) {
        this.xst = d;
    }

    public int fmf() {
        return this.ConfigType;
    }

    public void cbq(int n) {
        this.ConfigType = n;
    }

    public dnp jas() {
        dnp dnp2 = new dnp();
        dnp2.aal(this.xns);
        dnp2.aac(this.xnt);
        dnp2.setSpecialEffectType(this.SpecialEffectType);
        dnp2.afi(this.xst);
        dnp2.cbq(this.ConfigType);
        return dnp2;
    }

    public String iyv() {
        if (this.xns == null) {
            return null;
        }
        return this.xns.name();
    }

    public String cja() {
        return SFSpecialEffectConstants.cch(this.SpecialEffectType);
    }

    public String iyw() {
        if (this.xnt == null) {
            return null;
        }
        return this.xnt.name();
    }

    public SFSkillConstants$VisibilityTypes jat() {
        if ((this.ConfigType & 1) > 0) {
            return SFSkillConstants$VisibilityTypes.VISIBILITY_PUBLIC;
        }
        if ((this.ConfigType & 2) > 0) {
            return SFSkillConstants$VisibilityTypes.VISIBILITY_CLAN;
        }
        if ((this.ConfigType & 4) > 0) {
            return SFSkillConstants$VisibilityTypes.VISIBILITY_PARTY;
        }
        if ((this.ConfigType & 8) > 0) {
            return SFSkillConstants$VisibilityTypes.VISIBILITY_PRIVATE;
        }
        return null;
    }

    public boolean jau() {
        return (this.ConfigType & 0x10) > 0;
    }

    public boolean jav() {
        return (this.ConfigType & 0x20) > 0;
    }

    public boolean jaw() {
        return (this.ConfigType & 0x40) > 0;
    }

    public boolean jax() {
        return (this.ConfigType & 0x80) > 0;
    }

    public boolean jay() {
        return (this.ConfigType & 0x100) > 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpecialEffectInfo: SkillPart='");
        stringBuilder.append(this.iyv());
        stringBuilder.append("' TargetObject='");
        stringBuilder.append(this.iyw());
        stringBuilder.append("' SpecialEffectName='");
        stringBuilder.append(this.cja());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

