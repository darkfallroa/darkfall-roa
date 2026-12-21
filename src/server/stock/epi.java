// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$VisibilityTypes;

public class epi {
    public static final int fuK = 1;
    public static final int fuL = 2;
    public static final int fuM = 4;
    public static final int fuN = 8;
    public static final int fuO = 16;
    public static final int fuP = 32;
    public static final int fuQ = 64;
    public static final int fuR = 128;
    public static final int fuS = 256;
    private SFSkillConstants$SkillPartTypes ehJ = null;
    private SFSkillConstants$TargetObjectTypes ehK = null;
    private int SpecialEffectType = 0;
    private double fuT = 0.0;
    private int ConfigType = 0;

    public SFSkillConstants$SkillPartTypes alW() {
        return this.ehJ;
    }

    public void a(SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        this.ehJ = sFSkillConstants$SkillPartTypes;
    }

    public SFSkillConstants$TargetObjectTypes alX() {
        return this.ehK;
    }

    public void a(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        this.ehK = sFSkillConstants$TargetObjectTypes;
    }

    public int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public void setSpecialEffectType(int n2) {
        this.SpecialEffectType = n2;
    }

    public double aFw() {
        return this.fuT;
    }

    public void as(double d2) {
        this.fuT = d2;
    }

    public int rY() {
        return this.ConfigType;
    }

    public void rd(int n2) {
        this.ConfigType = n2;
    }

    public epi aFx() {
        epi epi2 = new epi();
        epi2.a(this.ehJ);
        epi2.a(this.ehK);
        epi2.setSpecialEffectType(this.SpecialEffectType);
        epi2.as(this.fuT);
        epi2.rd(this.ConfigType);
        return epi2;
    }

    public String amb() {
        if (this.ehJ == null) {
            return null;
        }
        return this.ehJ.name();
    }

    public String getSpecialEffectName() {
        return lut.N(this.SpecialEffectType);
    }

    public String amc() {
        if (this.ehK == null) {
            return null;
        }
        return this.ehK.name();
    }

    public SFSkillConstants$VisibilityTypes aFy() {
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

    public boolean aFz() {
        return (this.ConfigType & 0x10) > 0;
    }

    public boolean aFA() {
        return (this.ConfigType & 0x20) > 0;
    }

    public boolean aFB() {
        return (this.ConfigType & 0x40) > 0;
    }

    public boolean aFC() {
        return (this.ConfigType & 0x80) > 0;
    }

    public boolean aFD() {
        return (this.ConfigType & 0x100) > 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpecialEffectInfo: SkillPart='");
        stringBuilder.append(this.amb());
        stringBuilder.append("' TargetObject='");
        stringBuilder.append(this.amc());
        stringBuilder.append("' SpecialEffectName='");
        stringBuilder.append(this.getSpecialEffectName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

