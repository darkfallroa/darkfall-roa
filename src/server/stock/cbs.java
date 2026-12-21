// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class cbs
extends gwp
implements kwm {
    private static final boolean bX = false;
    private static final float dwz = 1.0f;
    private guc dwA = null;
    private boolean dwB = false;
    private double dwC = 0.0;

    public cbs() {
        this.kXG = SFConstraintConstants$ConstraintTypes.STAMINA_CONSUME_PERFORMING_CONSTRAINT;
    }

    @Override
    protected final boolean o() {
        if (this.abg()) {
            return super.o();
        }
        return true;
    }

    private boolean abg() {
        if (this.dwA == null) {
            return false;
        }
        return this.dwA.abg();
    }

    @Override
    public void P() {
        if (this.ezX.cdE() && this.abg()) {
            super.P();
        }
    }

    @Override
    public void xc() {
        assert (this.dwA != null);
        boolean bl2 = this.abg();
        if (bl2) {
            double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
            if (this.dwB) {
                while (this.dwC <= d2) {
                    this.dwC += 1.0;
                    super.P();
                }
            } else {
                this.dwC = d2 + 1.0;
                super.P();
            }
        } else if (this.dwB) {
            this.dwC = 0.0;
        }
        this.dwB = bl2;
    }

    @Override
    public void nz() {
        this.dwA = (guc)this.ezX;
    }

    @Override
    public void nA() {
        this.dwA = null;
        this.dwB = false;
        this.dwC = 0.0;
    }
}

