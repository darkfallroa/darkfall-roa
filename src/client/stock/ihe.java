// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class ihe
implements kag {
    private final String aqgc;
    final /* synthetic */ ihb aqgd;

    ihe(ihb ihb2, String string) {
        this.aqgd = ihb2;
        this.aqgc = string;
    }

    @Override
    public String mth() {
        return this.aqgc;
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new ifp(this.aqgd.aqfv, null, sFPoint, sFSize);
    }
}

