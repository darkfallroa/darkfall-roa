// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kvx
implements kag {
    final /* synthetic */ String balo;
    final /* synthetic */ htr cxbg;
    final /* synthetic */ kvt balq;

    kvx(kvt kvt2, String string, htr htr2) {
        this.balq = kvt2;
        this.balo = string;
        this.cxbg = htr2;
    }

    @Override
    public String mth() {
        return this.balo;
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new kkp(this.balq.baky, null, sFPoint, sFSize, this.balq.baky.anri, this.cxbg, SFComponentInventory$PercentBarType.QUANTITY, this.balq.bakw);
    }
}

