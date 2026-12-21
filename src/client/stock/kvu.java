// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kvu
implements kag {
    final /* synthetic */ kvt balh;

    kvu(kvt kvt2) {
        this.balh = kvt2;
    }

    @Override
    public String mth() {
        return nfb.bsrx.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new kkp(this.balh.baky, null, sFPoint, sFSize, this.balh.baky.anri, this.balh.argr, SFComponentInventory$PercentBarType.QUANTITY, this.balh.bakw);
    }
}

