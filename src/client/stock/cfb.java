// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class cfb
extends ceh
implements cfk {
    private int SkillType = 0;
    private float SkillLevel;
    private float gpi = 0.0f;

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    @Override
    public float cce() {
        return this.SkillLevel;
    }

    public void abx(float f) {
        this.SkillLevel = f;
    }

    @Override
    public float cbu() {
        return this.gpi;
    }

    public void abs(float f) {
        this.gpi = f;
    }

    @Override
    public final ceh flo() {
        return (ceh)((Object)this.fsj());
    }

    public boolean equals(Object object) {
        if (object instanceof cfb) {
            cfb cfb2 = (cfb)object;
            return this.GUID.equals(cfb2.getGUID());
        }
        return false;
    }

    public final cfn ftm() {
        cfn cfn2 = SFGamelogicInfo.dxc(this.SkillType);
        if (cfn2 == null) {
            // empty if block
        }
        return cfn2;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' SkillLevel=");
        stringBuilder.append(this.SkillLevel);
        stringBuilder.append(" Cost=");
        stringBuilder.append(this.gpi);
        return stringBuilder.toString();
    }

    @Override
    public cfh fsj() {
        cfb cfb2 = new cfb();
        cfb2.ath(this.GUID);
        cfb2.aep(this.SkillType);
        cfb2.abx(this.SkillLevel);
        cfb2.abs(this.gpi);
        return cfb2;
    }

    @Override
    public String fsk() {
        return this.getSkillName();
    }

    @Override
    public nlg fsl() {
        return new nmc(this.fsk());
    }

    @Override
    public float getAdvancementRate() {
        return 0.0f;
    }

    @Override
    public float ftn() {
        return 0.0f;
    }

    @Override
    public boolean fsn() {
        return true;
    }

    @Override
    public cfi fso() {
        return this.ftm();
    }
}

