// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFSize;

class sjq
implements sky {
    final /* synthetic */ String cwig;
    final /* synthetic */ int[] cwih;
    final /* synthetic */ kgi cwii;

    sjq(kgi kgi2, String string, int[] nArray) {
        this.cwii = kgi2;
        this.cwig = string;
        this.cwih = nArray;
    }

    @Override
    public SFComponent abo(SFSize sFSize) {
        return new qgm(this.cwii.anzq, "Journal records panel " + this.cwig, sFSize, this.cwih);
    }
}

