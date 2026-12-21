// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentClanHoldingsTab;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kjy
implements kag {
    final /* synthetic */ kjr ayus;

    kjy(kjr kjr2) {
        this.ayus = kjr2;
    }

    @Override
    public String mth() {
        return nfb.brzd.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new SFComponentClanHoldingsTab(this.ayus.anzq, "Holdings tab", sFSize);
    }
}

