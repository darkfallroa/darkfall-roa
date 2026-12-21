// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kjw
implements kag {
    final /* synthetic */ kjr ayuq;

    kjw(kjr kjr2) {
        this.ayuq = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzb.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new kny(this.ayuq.anzq, "personnel", sFSize);
    }
}

