// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ieu
implements ndk {
    static final /* synthetic */ boolean ctdy;
    final /* synthetic */ iem apyi;

    ieu(iem iem2) {
        this.apyi = iem2;
    }

    @Override
    public final void observeEvent() {
        hry hry2 = (hry)iem.apxh.prk();
        if (hry2 != null) {
            if (!this.apyi.aad(hry2)) {
                this.apyi.axfv.aaa(this.apyi.mya().awtk.awkh);
                return;
            }
            int n = (int)this.apyi.apgu.pvh().oub();
            if (n < 1) {
                if (!ctdy) {
                    throw new AssertionError((Object)("Invalid value: " + n));
                }
                n = 1;
            }
            this.apyi.apxk = --n;
            this.apyi.aab(hry2, n);
        }
    }

    static {
        ctdy = !iem.class.desiredAssertionStatus();
    }
}

