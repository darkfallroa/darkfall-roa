// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class lys
extends kkg {
    private int NF = 0;

    public lys() {
        this.kXG = SFConstraintConstants$ConstraintTypes.OBJECT_STATE_VALUE_CONSTRAINT;
    }

    public int Vf() {
        return this.NF;
    }

    public void iP(int n2) {
        this.NF = n2;
    }

    @Override
    protected boolean o() {
        assert (this.NF > 0);
        this.bG = null;
        this.bH = null;
        keb keb2 = this.ezX.aty().bWI().iH().LI();
        boolean bl2 = this.b(keb2, this.NF);
        if (bl2) {
            return true;
        }
        this.sk(this.NF);
        return false;
    }

    @Override
    protected boolean aLC() {
        assert (this.NF > 0);
        this.bG = null;
        this.bH = null;
        keb keb2 = this.ezX.aty().bWI().iH().LI();
        boolean bl2 = this.a(keb2, this.NF);
        if (bl2) {
            return true;
        }
        this.Hr(this.NF);
        return false;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        lys lys2 = (lys)lfn2;
        lys2.iP(this.NF);
    }
}

