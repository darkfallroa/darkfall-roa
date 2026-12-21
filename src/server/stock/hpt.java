// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class hpt
extends gty {
    private boolean fyc = true;
    private int egi = 0;

    public hpt() {
        this.kXG = SFConstraintConstants$ConstraintTypes.RESOURCE_FUNCTION_QUANTITY_CONSTRAINT;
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
    protected int ep() {
        if (this.fyc) {
            if (!djw.am(0, this.egi)) {
                return 0;
            }
            return (int)djw.c((kor)this.ezX, this.egi);
        }
        if (!djw.am(this.ezX.gQ(), this.egi)) {
            return 0;
        }
        return (int)djw.b((kor)this.ezX, this.egi);
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        hpt hpt2 = (hpt)lfn2;
        hpt2.hD(this.fyc);
        hpt2.nY(this.egi);
    }
}

