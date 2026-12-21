// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kka
implements kag {
    final /* synthetic */ kjr ayuu;

    kka(kjr kjr2) {
        this.ayuu = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzg.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new klu(this.ayuu.anzq, "diplomacy", sFSize);
    }
}

