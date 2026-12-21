// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dyh {
    private int SkillType = 0;
    private int cxk = 1;
    private float aann = 0.0f;

    public dyh(int n, int n2, float f) {
        this.SkillType = n;
        this.cxk = n2;
        this.aann = f;
    }

    public int aod() {
        return this.SkillType;
    }

    public int aoe() {
        return this.cxk;
    }

    public float kee() {
        return this.aann;
    }

    public String toString() {
        return "SFProcEffect for Skill Type " + this.SkillType + " name: " + SFGamelogicInfo.sbz().dww(this.SkillType) + " Level " + this.cxk + " Probability " + this.aann;
    }

    public boolean aac(dyh dyh2) {
        return dyh2 != null && this.SkillType == dyh2.SkillType;
    }
}

