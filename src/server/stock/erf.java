// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class erf
extends kk {
    private boolean fyc = true;
    private int egi = 0;

    public erf() {
        this.kXG = SFConstraintConstants$ConstraintTypes.SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT;
    }

    public boolean aHw() {
        return this.fyc;
    }

    public void hD(boolean bl2) {
        this.fyc = bl2;
    }

    public int aqh() {
        return this.egi;
    }

    public void nY(int n2) {
        this.egi = n2;
    }

    public String aqi() {
        return dzg.nv(this.egi);
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        erf erf2 = (erf)lfn2;
        erf2.hD(this.fyc);
        erf2.nY(this.egi);
    }

    @Override
    protected float gS() {
        assert (this.ezX != null);
        if (this.fyc) {
            if (!djw.am(0, this.egi)) {
                return 0.0f;
            }
            return djw.c((kor)this.ezX, this.egi);
        }
        if (!djw.am(this.ezX.gQ(), this.egi)) {
            return 0.0f;
        }
        return djw.b((kor)this.ezX, this.egi);
    }
}

