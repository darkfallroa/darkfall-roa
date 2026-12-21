// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class rzq
implements kag {
    final /* synthetic */ ijd ctng;

    rzq(ijd ijd2) {
        this.ctng = ijd2;
    }

    @Override
    public String mth() {
        return this.ctng.aqmq.okk() ? nfb.bqma.fjh() : nfb.bqlz.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        ikv ikv2 = new ikv(this.ctng.nax(), null, sFPoint, sFSize, this.ctng.aqmq.okj(), this.ctng.aqmq.okk());
        return ikv2;
    }
}

