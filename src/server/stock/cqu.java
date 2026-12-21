// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class cqu {
    private static final boolean Xi = false;
    private static final double dTE = 0.06;
    private final bga dTF;
    private azt dTG = null;
    private azt dTH = null;
    private boolean dTI = false;

    public cqu(bga bga2) {
        assert (bga2 != null);
        assert (!bga2.isServerObject());
        this.dTF = bga2;
    }

    public boolean aiQ() {
        return this.dTI;
    }

    public void eL(boolean bl2) {
        this.dTI = bl2;
    }

    public void A(SFGameTime sFGameTime) {
        if (this.dTG != null && this.dTG.hT <= sFGameTime.TotalTime) {
            this.dTF.c(this.dTG);
            this.dTG = null;
        }
    }

    public void a(azt azt2) {
        if (this.dTI) {
            this.dTI = false;
        } else if (this.dTH != null && this.dTH.equals(azt2)) {
            return;
        }
        this.dTH = azt2.Hf();
        if (this.dTG == null) {
            if (azt2.brO) {
                assert (azt2.brU != null);
                assert (azt2.brU.length > 0);
                this.dTF.c(azt2);
            } else {
                this.dTG = azt2.Hf();
                this.dTG.hT = this.aiR() + 0.06;
                azt2.brO = true;
                this.dTF.c(azt2);
            }
        } else {
            assert (!this.dTG.brO);
            if (azt2.brO) {
                assert (azt2.brU != null);
                assert (azt2.brU.length > 0);
                this.dTG = null;
                this.dTF.c(azt2);
            } else {
                this.dTG = azt2.Hf();
                this.dTG.hT = this.aiR() + 0.06;
                azt2.brO = true;
                this.dTF.c(azt2);
            }
        }
    }

    private double aiR() {
        return this.dTF.pY().getMessageDelegator().yx().TotalTime;
    }
}

