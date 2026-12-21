// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ijf
implements kag {
    final /* synthetic */ ijd aqmt;

    ijf(ijd ijd2) {
        this.aqmt = ijd2;
    }

    @Override
    public String mth() {
        return "Contracts";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new sla(this.aqmt.nax(), null, sFSize);
    }
}

