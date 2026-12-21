// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kjt
implements kag {
    final /* synthetic */ kjr ayun;

    kjt(kjr kjr2) {
        this.ayun = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzi.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new lcf(this.ayun.anzq, "SiegeWindow", sFSize);
    }
}

