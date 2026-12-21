// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFSize;

class sjp
implements sky {
    final /* synthetic */ int cwie;
    final /* synthetic */ kgi cwif;

    sjp(kgi kgi2, int n) {
        this.cwif = kgi2;
        this.cwie = n;
    }

    @Override
    public SFComponent abo(SFSize sFSize) {
        return new khk(this.cwif.anzq, "Journal social panel", sFSize, this.cwie);
    }
}

