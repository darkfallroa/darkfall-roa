// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.Set;
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bxh
extends fav {
    private final jx[] ddJ;
    private boolean Initialized;
    private final EnumSet ddK = EnumSet.noneOf(SFModifierOfAction.class);

    public bxh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, wg wg2, hbe hbe2, Object object) {
        super(hnf2, string, sFPoint, sFSize, wg2, hbe2, object);
        jav jav2 = this.cN().baK;
        ill ill2 = jav2.bNY();
        lgq lgq2 = ill2.jD("TAB");
        this.ddJ = new jx[]{new jx(lgq2, EnumSet.of(SFModifierOfAction.LeftAlt)), new jx(lgq2, EnumSet.of(SFModifierOfAction.RightAlt)), new jx(lgq2, EnumSet.of(SFModifierOfAction.LeftShift, SFModifierOfAction.LeftAlt)), new jx(lgq2, EnumSet.of(SFModifierOfAction.LeftShift, SFModifierOfAction.RightAlt)), new jx(lgq2, EnumSet.of(SFModifierOfAction.RightShift, SFModifierOfAction.LeftAlt)), new jx(lgq2, EnumSet.of(SFModifierOfAction.RightShift, SFModifierOfAction.RightAlt))};
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected lmh a(fef fef2) {
        if (!fef2.fYo) {
            return null;
        }
        jav jav2 = this.cN().baK;
        SFModifierOfAction sFModifierOfAction = jav2.a(fef2.fYn);
        if (sFModifierOfAction != null) {
            if (fef2.fYo) {
                this.ddK.add(sFModifierOfAction);
            } else {
                this.ddK.remove((Object)sFModifierOfAction);
            }
            return null;
        }
        for (int i2 = 0; i2 < this.ddJ.length; ++i2) {
            if (fef2.fYn != this.ddJ[i2].pA || !this.k(this.ddJ[i2].oG)) continue;
            return null;
        }
        return new lmh(jav2, fef2.fYn, this.ddK);
    }

    private boolean k(Set set) {
        boolean bl2 = this.l(set);
        assert (bl2 == this.ddK.containsAll(set));
        return bl2;
    }

    private boolean l(Set set) {
        for (SFModifierOfAction sFModifierOfAction : set) {
            if (this.ddK.contains((Object)sFModifierOfAction)) continue;
            return false;
        }
        return true;
    }
}

