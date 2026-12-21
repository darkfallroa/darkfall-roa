// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ldh
extends lcy {
    public final nqk bbma;
    private final ndw[] cxct;
    private final ndk bbmb = new ldi(this);
    private boolean Initialized;

    public ldh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj krj2, int n, nqk nqk2) {
        this(kbr2, string, sFPoint, sFSize, lda2, krj2, n, nqk2, (ndw[])nqk2.sst().bvhi.getEnumConstants());
    }

    public ldh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj krj2, int n, nqk nqk2, ndw[] ndwArray) {
        this(kbr2, string, sFPoint, sFSize, lda2, krj2, n, nqk2, ndwArray, new lgc(ndwArray));
    }

    private ldh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj krj2, int n, nqk nqk2, ndw[] ndwArray, lgc lgc2) {
        super(kbr2, string, sFPoint, sFSize, lda2, krj2, n, (lfz)lgc2, null);
        this.bbma = nqk2;
        this.cxct = ndwArray;
        this.bbks.dem(this.aad(nqk2.sss()));
        this.pun();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void pbu() {
        super.pbu();
        int n = this.bbks.pca();
        if (n < 0 || n >= this.cxct.length) {
            return;
        }
        this.bbma.aaa(this.cxct[n]);
    }

    final void pun() {
        this.bbks.dem(this.aad(this.bbma.sss()));
    }

    private int aad(ndw ndw2) {
        for (int i = 0; i < this.cxct.length; ++i) {
            if (this.cxct[i] != ndw2) continue;
            return i;
        }
        return 0;
    }

    private void bal(boolean bl) {
        this.bbma.sqw().aaa(bl, this.bbmb);
    }
}

