// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class azs {
    public int SkillType = 0;
    public enh brF = null;
    private float brG = 0.0f;
    private double brH = 0.0;
    private float brI = -1.0f;
    static final /* synthetic */ boolean s;
    final /* synthetic */ fqj brJ;

    public azs(fqj fqj2, int n2, enh enh2, float f2) {
        this.brJ = fqj2;
        if (!s && n2 <= 0) {
            throw new AssertionError();
        }
        if (!s && enh2 == null) {
            throw new AssertionError();
        }
        if (!s && enh2.ftl == null) {
            throw new AssertionError();
        }
        if (!s && enh2.ftl.length <= 1) {
            throw new AssertionError();
        }
        if (!s && !((double)f2 > 0.0)) {
            throw new AssertionError();
        }
        this.SkillType = n2;
        this.brF = enh2;
        this.brG = f2;
        this.brH = fqj.a((fqj)fqj2).TotalTime + (double)this.brG;
        this.bV(0.0f);
        this.brI = 0.0f;
    }

    public void xc() {
        if (!s && this.Hd()) {
            throw new AssertionError();
        }
        float f2 = this.He();
        this.bV(f2);
        this.brI = f2;
    }

    public boolean Hd() {
        if (!s && !(this.brI <= 1.0f)) {
            throw new AssertionError();
        }
        return this.brI == 1.0f;
    }

    private void bV(float f2) {
        block5: for (jwr jwr2 : this.brF.ftl) {
            if (!(jwr2.bVz() <= f2) || !(jwr2.bVz() > this.brI)) continue;
            switch (jwr2.kJ()) {
                case SYNCHRONIZED_ANIMATION_DYNAMIC: 
                case SYNCHRONIZED_ANIMATION_SIMPLE: {
                    Object object = (nl)jwr2;
                    fqj.a(this.brJ, ((nl)object).kI(), this.brG);
                    continue block5;
                }
                case SYNCHRONIZED_SPECIALEFFECT: {
                    fqj.a(this.brJ, this.SkillType, (dzq)jwr2);
                    continue block5;
                }
                case SYNCHRONIZED_STATECHANGE: {
                    Object object = fqj.b(this.brJ).Go(this.SkillType);
                    if (object == null) {
                        return;
                    }
                    ((loa)object).con();
                    continue block5;
                }
            }
        }
    }

    private float He() {
        if (!s && !(this.brI < 1.0f)) {
            throw new AssertionError();
        }
        float f2 = 1.0f;
        if (fqj.a((fqj)this.brJ).TotalTime < this.brH) {
            f2 = 1.0f - (float)((this.brH - fqj.a((fqj)this.brJ).TotalTime) / (double)this.brG);
        }
        return f2;
    }

    static {
        s = !fqj.class.desiredAssertionStatus();
    }
}

