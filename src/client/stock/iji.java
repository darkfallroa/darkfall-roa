// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class iji
implements kag {
    final /* synthetic */ ijd aqmw;

    iji(ijd ijd2) {
        this.aqmw = ijd2;
    }

    @Override
    public String mth() {
        return nfb.bqlt.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new ila(this.aqmw.nax(), null, sFPoint, sFSize);
    }
}

