// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hha
extends jyq
implements iur {
    private int SkillType = 0;
    private float SkillLevel;
    private float oM = 0.0f;

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    @Override
    public float NM() {
        return this.SkillLevel;
    }

    public void cq(float f2) {
        this.SkillLevel = f2;
    }

    @Override
    public float mV() {
        return this.oM;
    }

    public void al(float f2) {
        this.oM = f2;
    }

    @Override
    public final jyq vz() {
        return (jyq)((Object)this.aLR());
    }

    public boolean equals(Object object) {
        if (object instanceof hha) {
            hha hha2 = (hha)object;
            return this.GUID.equals(hha2.getGUID());
        }
        return false;
    }

    public final gau bpN() {
        gau gau2 = hsj.AN(this.SkillType);
        if (gau2 == null) {
            // empty if block
        }
        return gau2;
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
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
        stringBuilder.append(this.oM);
        return stringBuilder.toString();
    }

    @Override
    public fbg aLR() {
        hha hha2 = new hha();
        hha2.setGUID(this.GUID);
        hha2.au(this.SkillType);
        hha2.cq(this.SkillLevel);
        hha2.al(this.oM);
        return hha2;
    }

    @Override
    public String aLS() {
        return this.getSkillName();
    }

    @Override
    public hbe aLT() {
        return new fsj(this.aLS());
    }

    @Override
    public float getAdvancementRate() {
        return 0.0f;
    }

    @Override
    public float bpO() {
        return 0.0f;
    }

    @Override
    public boolean aLU() {
        return true;
    }

    @Override
    public ffv aLV() {
        return this.bpN();
    }
}

