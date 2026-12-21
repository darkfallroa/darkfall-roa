// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;

class ijv
implements ndk {
    private hhz aley;
    private final nft aqog;
    private final boolean aqoh;
    private final SFComponentText aqoi;
    lft aqoj;
    static final /* synthetic */ boolean aqok;
    final /* synthetic */ ijo aqol;

    ijv(ijo ijo2, nft nft2, boolean bl, SFComponentText sFComponentText) {
        this.aqol = ijo2;
        this.aqog = nft2;
        this.aqoh = bl;
        this.aqoi = sFComponentText;
    }

    public void aaa(hhz hhz2) {
        this.aley = hhz2;
    }

    @Override
    public final void observeEvent() {
        if (this.aley == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "observeEvent() : Selector is null!");
            if (!aqok) {
                throw new AssertionError();
            }
            return;
        }
        int n = this.aley.lwv();
        int n2 = n++;
        int n3 = this.aqog.bszt.length;
        if (!this.aqoh) {
            --n;
        }
        if (n < 0) {
            n = n3 - 1;
        } else if (n >= n3) {
            n = 0;
        }
        this.agp(n, n2);
    }

    void nbf() {
        String string = this.aqog.bszt[this.aley.lwv()];
        if (string.length() == 0) {
            if (this.aqoi != null) {
                float f = 0.0f;
                if (this.aley.lwv() != this.aqol.aaa(this.aqog)) {
                    f = 150.0f;
                }
                this.aqoj.bga(f == 0.0f);
                this.aqoi.bdx(new nlv(f).fjh());
            }
        } else {
            int n = SFGamelogicInfo.sby().arm(string);
            if (this.aqoi != null && n > 0) {
                float f = 150.0f;
                njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
                f = njb2 != null ? this.aqol.aae(njb2) : 0.0f;
                if (this.aley.lwv() == this.aqol.aaa(this.aqog)) {
                    f = 0.0f;
                }
                this.aqoi.bdx(new nlv(f).fjh());
                this.aqoj.bga(f == 0.0f);
            }
        }
    }

    private void agp(int n, int n2) {
        this.aley.cwm(n);
        this.aqog.arxk = n;
        this.aley.ayg(this.aqol.aft(this.aley.lwv(), this.aley.lww()));
        String string = this.aqog.bszt[n];
        if (string.length() == 0) {
            int n3 = SFGamelogicInfo.sby().arm(this.aqog.bszt[n2]);
            this.aqol.aaa(2, n3, null);
            if (this.aqoi != null) {
                float f = 0.0f;
                if (n != this.aqol.aaa(this.aqog)) {
                    f = 150.0f;
                }
                this.aqoj.bga(f == 0.0f);
                this.aqoi.bdx(new nlv(f).fjh());
            }
        } else {
            int n4 = SFGamelogicInfo.sby().arm(string);
            this.aqol.aaa(1, n4, null);
            if (this.aqoi != null && n4 > 0) {
                float f = 150.0f;
                njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n4);
                f = njb2 != null ? this.aqol.aae(njb2) : 0.0f;
                if (n == this.aqol.aaa(this.aqog)) {
                    f = 0.0f;
                }
                this.aqoj.bga(f == 0.0f);
                this.aqoi.bdx(new nlv(f).fjh());
            }
        }
        this.aqol.nbc();
    }

    public final void nbg() {
        int n;
        int n2 = this.aley.lwv();
        if (n2 == (n = this.aqol.aaa(this.aqog))) {
            return;
        }
        this.agp(n, n2);
    }

    static {
        aqok = !ijo.class.desiredAssertionStatus();
    }
}

