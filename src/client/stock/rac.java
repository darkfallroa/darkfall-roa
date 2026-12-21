// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rac
extends djy {
    private boolean ckot = true;

    @Override
    protected void aac(dnq dnq2) {
        super.aac(dnq2);
        this.ckot = true;
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 == null || aiq2.vin() == null) {
            return;
        }
        qta qta2 = aiq2.vin();
        this.ckot = qta2.eub(this.SkillType);
        if (!this.ckot) {
            this.vuo = true;
            this.rcs.aeu(this.SkillType, this.SkillType);
            this.wjq();
        }
    }

    private void wjq() {
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 != null && aiq2.vin() != null) {
            aiq2.vin().etu(this.SkillType);
        }
    }

    @Override
    protected boolean cao(int n) {
        return this.ckot;
    }
}

