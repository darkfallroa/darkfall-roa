// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class idh
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bji iKR;

    idh(bji bji2) {
        this.iKR = bji2;
    }

    public void a(fmm fmm2) {
        if (!s && !bji.a(this.iKR)) {
            throw new AssertionError();
        }
        if (fmm2.l().equals(bji.b(this.iKR))) {
            boolean bl2 = !fmm2.aQU();
            SFRectangle sFRectangle = new SFRectangle(fmm2.aQR(), fmm2.aQT(), fmm2.aQS() - fmm2.aQR(), fmm2.aQQ() - fmm2.aQT());
            this.iKR.a(bl2, sFRectangle);
        }
    }

    static {
        s = !bji.class.desiredAssertionStatus();
    }
}

