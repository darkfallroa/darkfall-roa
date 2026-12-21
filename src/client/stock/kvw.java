// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kvw
implements kag {
    final /* synthetic */ String cxbc;
    final /* synthetic */ int[] cxbd;
    final /* synthetic */ boolean cxbe;
    final /* synthetic */ boolean cxbf;
    final /* synthetic */ kvt baln;

    kvw(kvt kvt2, String string, int[] nArray, boolean bl, boolean bl2) {
        this.baln = kvt2;
        this.cxbc = string;
        this.cxbd = nArray;
        this.cxbe = bl;
        this.cxbf = bl2;
    }

    @Override
    public String mth() {
        return this.cxbc;
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        return new kkl(this.baln.baky, null, sFSize, this.baln.argr, this.cxbd, this.baln.bakw, this.cxbe, this.cxbf);
    }
}

