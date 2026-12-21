// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;

class djp {
    public int SkillType = 0;
    public dnt xfi = null;
    private float xfj = 0.0f;
    private double xfk = 0.0;
    private float xfl = -1.0f;
    static final /* synthetic */ boolean xfm;
    final /* synthetic */ djn xfn;

    public djp(djn djn2, int n, dnt dnt2, float f) {
        this.xfn = djn2;
        if (!xfm && n <= 0) {
            throw new AssertionError();
        }
        if (!xfm && dnt2 == null) {
            throw new AssertionError();
        }
        if (!xfm && dnt2.xth == null) {
            throw new AssertionError();
        }
        if (!xfm && dnt2.xth.length <= 1) {
            throw new AssertionError();
        }
        if (!xfm && !((double)f > 0.0)) {
            throw new AssertionError();
        }
        this.SkillType = n;
        this.xfi = dnt2;
        this.xfj = f;
        this.xfk = djn2.CurrentTime.TotalTime + (double)this.xfj;
        this.aly(0.0f);
        this.xfl = 0.0f;
    }

    public void bgf() {
        if (!xfm && this.iug()) {
            throw new AssertionError();
        }
        float f = this.iuh();
        this.aly(f);
        this.xfl = f;
    }

    public boolean iug() {
        if (!xfm && !(this.xfl <= 1.0f)) {
            throw new AssertionError();
        }
        return this.xfl == 1.0f;
    }

    private void aly(float f) {
        block5: for (dns dns2 : this.xfi.xth) {
            if (!(dns2.jbc() <= f) || !(dns2.jbc() > this.xfl)) continue;
            switch (dns2.jbb()) {
                case SYNCHRONIZED_ANIMATION_DYNAMIC: 
                case SYNCHRONIZED_ANIMATION_SIMPLE: {
                    Object object = (dnr)dns2;
                    this.xfn.aab(((dnr)object).jba(), this.xfj);
                    continue block5;
                }
                case SYNCHRONIZED_SPECIALEFFECT: {
                    this.xfn.aaa(this.SkillType, (dnu)dns2);
                    continue block5;
                }
                case SYNCHRONIZED_STATECHANGE: {
                    Object object = this.xfn.xfe.bzi(this.SkillType);
                    if (object == null) {
                        return;
                    }
                    ((SFActiveSkill)object).inj();
                    continue block5;
                }
            }
        }
    }

    private float iuh() {
        if (!xfm && !(this.xfl < 1.0f)) {
            throw new AssertionError();
        }
        float f = 1.0f;
        if (this.xfn.CurrentTime.TotalTime < this.xfk) {
            f = 1.0f - (float)((this.xfk - this.xfn.CurrentTime.TotalTime) / (double)this.xfj);
        }
        return f;
    }

    static {
        xfm = !djn.class.desiredAssertionStatus();
    }
}

