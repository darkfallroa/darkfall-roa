// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public abstract class bae
extends baa {
    private int SkillType = 0;

    public final int cjr() {
        return this.SkillType;
    }

    public final void apk(int n) {
        this.SkillType = n;
    }

    public final String cjs() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    @Override
    protected void aag(baa baa2) {
        super.aag(baa2);
        bae bae2 = (bae)baa2;
        bae2.apk(this.SkillType);
    }
}

