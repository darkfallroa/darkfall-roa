// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class kxl
implements ndn {
    final /* synthetic */ kxb basm;

    kxl(kxb kxb2) {
        this.basm = kxb2;
    }

    @Override
    public final boolean lwu() {
        this.basm.aaa(SFDirection1D.BACKWARD, false);
        return true;
    }
}

