// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class laz
extends kay {
    public static final lbb bbdj = new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL);
    private final nfo bbdk = new nfo();
    private final kvo bbdl;
    private final SFRectangle bbdm = new SFRectangle();
    private boolean Initialized;
    private SFSize bbdn = SFSize.btwg;
    private boolean bbdo = true;
    private int bbdp;
    private boolean bbdq;

    public laz(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2) {
        super(kbr2, string, sFPoint, sFSize);
        if (lbb2.bbdt == null) {
            this.bbdl = null;
        } else {
            this.bbdl = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, lbb2.bbdt);
            this.aal(this.bbdl);
            this.bbdl.abw(lbb2.bbdu);
        }
    }

    public final kvo psi() {
        return this.bbdl;
    }

    public final ndi psj() {
        return this.bbdk;
    }

    public final SFRectangle psk() {
        assert (this.Initialized);
        return new SFRectangle(this.bbdm);
    }

    public final void aac(nkh nkh2, SFColorRGBA sFColorRGBA) {
        if (this.bbdl == null) {
            return;
        }
        this.bbdl.aag(nkh2);
        this.bbdl.abw(sFColorRGBA);
    }

    public final void aak(SFRectangle sFRectangle) {
        assert (this.Initialized);
        assert (sFRectangle != null);
        if (sFRectangle.equals(this.bbdm)) {
            return;
        }
        this.bbdm.copyFrom(sFRectangle);
        this.pso();
    }

    public final SFSize psl() {
        assert (this.Initialized);
        return this.bbdn;
    }

    public final void aap(SFSize sFSize) {
        assert (this.Initialized);
        this.bbdn = sFSize;
    }

    public final int aaq(SFDimension sFDimension) {
        assert (this.Initialized);
        return this.bbdn.aaf(sFDimension);
    }

    public final void aap(SFDimension sFDimension, int n) {
        assert (this.Initialized);
        this.bbdn = this.bbdn.aar(sFDimension, n);
    }

    public final void psm() {
        assert (this.Initialized);
        if (this.bbdp > 0) {
            this.bbdq = true;
            return;
        }
        this.lzv();
        this.bbdq = false;
    }

    public final int aab(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        assert (this.Initialized);
        return this.aaa(sFDimension, sFDirection1D, n);
    }

    public final boolean psn() {
        return this.bbdo;
    }

    public final void bgl(boolean bl) {
        this.bbdo = bl;
    }

    public final int aaq(SFDimension sFDimension, int n) {
        assert (this.Initialized);
        return this.aaa(sFDimension, n);
    }

    public final void bgm(boolean bl) {
        this.bbdp += bl ? 1 : -1;
        assert (this.bbdp >= 0);
        if (this.bbdp == 0 && this.bbdq) {
            this.psm();
            assert (!this.bbdq);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bbdl.ahm(this.ovt(), this.ovu());
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        assert (this.bbdk.saz());
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.bbdl.ahm(this.ovt(), this.ovu());
        this.psm();
    }

    protected int aaa(SFDimension sFDimension, int n) {
        int n2 = this.aaf(sFDimension) - n;
        if (n2 < 0) {
            return 0;
        }
        return this.aab(sFDimension, SFDirection1D.FORWARD, n2) - n2;
    }

    public void lzv() {
    }

    protected int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        assert (this.Initialized);
        int n2 = this.aaa(sFDimension);
        if (n2 == 0) {
            return n;
        }
        n /= n2;
        switch (sFDirection1D) {
            case FORWARD: {
                ++n;
                break;
            }
            case BACKWARD: {
                --n;
                break;
            }
            case NONE: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return n *= n2;
    }

    protected int aaa(SFDimension sFDimension) {
        return 0;
    }

    protected void pso() {
        assert (this.Initialized);
        this.bbdk.say();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

