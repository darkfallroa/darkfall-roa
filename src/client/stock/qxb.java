// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class qxb
implements kag {
    final /* synthetic */ ijd cjsk;

    qxb(ijd ijd2) {
        this.cjsk = ijd2;
    }

    @Override
    public String mth() {
        return "Trials";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new sbn(this.cjsk.nax(), null, sFSize);
    }
}

