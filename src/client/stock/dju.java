// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dju
extends djy {
    private float wze = 0.0f;
    private float xga = 0.0f;
    private float wzq = 0.0f;
    private float xgb = 0.0f;
    private float xgc = 0.0f;
    private float wzf = 0.0f;

    public void ali(float f) {
        this.wze = f;
    }

    public void amd(float f) {
        this.xga = f;
    }

    public void aln(float f) {
        this.wzq = f;
    }

    public void ame(float f) {
        this.xgb = f;
    }

    public void amf(float f) {
        this.xgc = f;
    }

    public void alj(float f) {
        this.wzf = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wze;
            }
            case 4: {
                return this.xga;
            }
            case 5: {
                return this.wzq;
            }
            case 8: {
                return this.xgb;
            }
            case 9: {
                return this.xgc;
            }
            case 10: {
                return this.wzf;
            }
        }
        return super.bwk(n);
    }

    @Override
    protected void aac(dnq dnq2) {
        dnq2.SourcePosition = this.rcs.isy().gdz() != null ? this.rcs.isy().gdz().gav() : dnq2.TargetPosition;
        dnq2.hjk = this.rcs.isy().getGUID();
        dnq2.xsv = this.rcs.isy().getObjectType();
        dnq2.hjm = this.SkillType;
        dnq2.xsw = 0.0f;
        dnq2.Magnitude = dhk.aad((dhf)this, 772);
        dnq2.Duration = 0.0f;
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dju dju2 = (dju)dhf2;
        dju2.ali(this.wze);
        dju2.amd(this.xga);
        dju2.aln(this.wzq);
        dju2.ame(this.xgb);
        dju2.amf(this.xgc);
        dju2.alj(this.wzf);
    }
}

