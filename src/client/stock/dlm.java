// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dlm
extends djq {
    private SFVector3 xaj = null;

    public SFVector3 isf() {
        return this.xaj;
    }

    public void afi(SFVector3 sFVector3) {
        this.xaj = sFVector3;
    }

    @Override
    public String iou() {
        return "SFJumpSkill";
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dlm dlm2 = (dlm)dhf2;
        dlm2.afi(this.xaj.createCopy());
    }

    @Override
    public void imp() {
        this.rcs.isy().hah().etv();
        this.iui();
    }
}

