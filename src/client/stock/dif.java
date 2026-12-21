// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dif
extends dhs {
    private SFVector3 xaj = null;

    public SFVector3 isf() {
        return this.xaj;
    }

    public void afi(SFVector3 sFVector3) {
        this.xaj = sFVector3;
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dif dif2 = (dif)dhf2;
        dif2.afi(this.xaj.createCopy());
    }

    @Override
    public void imp() {
        this.rcs.isy().hah().etv();
        this.rcs.isy().haq().etv();
    }
}

