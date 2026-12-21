// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kvv
implements kag {
    final /* synthetic */ kvt bali;

    kvv(kvt kvt2) {
        this.bali = kvt2;
    }

    @Override
    public String mth() {
        return nfb.bsry.fjh();
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new krv(this.bali.baky, SFPoint.ZERO, sFSize, this.bali.argr, this.bali.bakw);
    }
}

